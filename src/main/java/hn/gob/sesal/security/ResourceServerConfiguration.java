package hn.gob.sesal.security;

import java.io.IOException;
import java.net.URI;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimValidator;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint;
import org.springframework.security.oauth2.server.resource.web.access.BearerTokenAccessDeniedHandler;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import hn.gob.sesal.response.ErrorResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.json.JsonMapper;

@Configuration(proxyBeanMethods = false)
public class ResourceServerConfiguration {

    private static final String CSRF_HEADER = "X-XSRF-TOKEN";

    @Bean
    JwtDecoder jwtDecoder(@Value("${security.jwt.issuer}") String issuer,
            @Value("${security.jwt.jwks-uri}") String jwksUri,
            @Value("${security.jwt.audience}") String audience) {
        Assert.hasText(issuer, "Se requiere TOKEN_JWT_ISSUER");
        Assert.hasText(jwksUri, "Se requiere SECURITY_JWT_JWKS_URI");
        Assert.hasText(audience, "Se requiere SECURITY_JWT_AUDIENCE");
        var decoder = NimbusJwtDecoder.withJwkSetUri(jwksUri)
                .jwsAlgorithm(SignatureAlgorithm.RS256)
                .build();
        decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<Jwt>(
                JwtValidators.createDefaultWithIssuer(issuer),
                new JwtClaimValidator<List<String>>("aud", values -> values != null && values.contains(audience)),
                new JwtClaimValidator<String>("sub", StringUtils::hasText),
                new JwtClaimValidator<Object>("exp", value -> value != null)));
        return decoder;
    }

    @Bean
    CookieCsrfTokenRepository csrfRepository(Environment environment,
            @Value("${security.cookies.csrf-name}") String cookieName,
            @Value("${security.cookies.secure}") boolean secure,
            @Value("${security.cookies.same-site}") String sameSite) {
        Assert.state(secure || environment.matchesProfiles("local & !prod & !production"),
                "Las cookies sin Secure requieren el perfil local");
        Assert.isTrue(List.of("Lax", "Strict", "None").contains(sameSite)
                && (secure || !"None".equals(sameSite)), "Configuración SameSite inválida");
        var repository = CookieCsrfTokenRepository.withHttpOnlyFalse();
        repository.setCookieName(cookieName);
        repository.setHeaderName(CSRF_HEADER);
        repository.setCookieCustomizer(cookie -> cookie.secure(secure).sameSite(sameSite).path("/"));
        return repository;
    }

    @Bean
    UrlBasedCorsConfigurationSource corsConfigurationSource(
            @Value("${security.cors-origins}") String configuredOrigins) {
        var origins = commaSeparatedValues(configuredOrigins);
        for (String origin : origins) {
            URI uri = URI.create(origin);
            Assert.isTrue(("https".equals(uri.getScheme()) || "http".equals(uri.getScheme()))
                    && uri.getHost() != null && uri.getRawUserInfo() == null && uri.getRawPath().isEmpty()
                    && uri.getRawQuery() == null && uri.getRawFragment() == null && !origin.contains("*"),
                    "Cada origen CORS debe indicar esquema, host y puerto opcional");
        }
        var cors = new CorsConfiguration();
        cors.setAllowedOrigins(origins);
        cors.setAllowCredentials(true);
        cors.setAllowedMethods(List.of("GET", "HEAD", "POST", "PUT", "OPTIONS"));
        cors.setAllowedHeaders(List.of("Content-Type", CSRF_HEADER));
        var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cors);
        return source;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, JwtDecoder decoder, JsonMapper json,
            CookieCsrfTokenRepository csrfRepository, UrlBasedCorsConfigurationSource corsSource,
            @Value("${security.cookies.access-name}") String accessCookie,
            @Value("${security.cookies.csrf-name}") String csrfCookie,
            @Value("${security.admin-users}") String configuredAdmins,
            @Value("${security.health-public}") boolean publicHealth) throws Exception {
        Assert.isTrue(accessCookie.matches("[A-Za-z0-9_-]+") && csrfCookie.matches("[A-Za-z0-9_-]+")
                && !accessCookie.equals(csrfCookie), "Los nombres de cookies deben ser válidos y distintos");
        var admins = commaSeparatedValues(configuredAdmins);
        var jwtAuthentication = new JwtAuthenticationConverter();
        jwtAuthentication.setPrincipalClaimName("sub");
        jwtAuthentication.setJwtGrantedAuthoritiesConverter(jwt -> admins.contains(jwt.getSubject())
                ? List.of(new SimpleGrantedAuthority("ROLE_ADMIN")) : List.of());
        var provider = new JwtAuthenticationProvider(decoder);
        provider.setJwtAuthenticationConverter(jwtAuthentication);

        var health = PathPatternRequestMatcher.withDefaults().matcher(HttpMethod.GET, "/actuator/health");
        var bearerEntryPoint = new BearerTokenAuthenticationEntryPoint();
        var bearerDeniedHandler = new BearerTokenAccessDeniedHandler();
        AuthenticationEntryPoint entryPoint = (request, response, failure) -> {
            bearerEntryPoint.commence(request, response, failure);
            writeError(json, request, response, HttpStatus.UNAUTHORIZED);
        };
        // Authenticate before CSRF so a rejected write can distinguish missing credentials from denied access.
        var bearerFilter = new BearerTokenAuthenticationFilter(new ProviderManager(provider), request -> {
            if ((publicHealth && health.matches(request)) || request.getCookies() == null) {
                return null;
            }
            for (Cookie cookie : request.getCookies()) {
                if (accessCookie.equals(cookie.getName()) && StringUtils.hasText(cookie.getValue())) {
                    return new BearerTokenAuthenticationToken(cookie.getValue());
                }
            }
            return null;
        });
        bearerFilter.setAuthenticationEntryPoint(entryPoint);

        return http
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .requestCache(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .logout(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(corsSource))
                .csrf(csrf -> csrf.spa().csrfTokenRepository(csrfRepository))
                .exceptionHandling(errors -> errors.authenticationEntryPoint(entryPoint)
                        .accessDeniedHandler((request, response, failure) -> {
                            var authentication = SecurityContextHolder.getContext().getAuthentication();
                            if (authentication == null) {
                                entryPoint.commence(request, response,
                                        new InsufficientAuthenticationException("Se requiere autenticación"));
                                return;
                            }
                            bearerDeniedHandler.handle(request, response, failure);
                            writeError(json, request, response, HttpStatus.FORBIDDEN);
                        }))
                .addFilterBefore(bearerFilter, CsrfFilter.class)
                .authorizeHttpRequests(routes -> {
                    if (publicHealth) {
                        routes.requestMatchers(health).permitAll();
                    }
                    routes.requestMatchers(HttpMethod.GET, "/api/applications/current/navigation").authenticated();
                    routes.requestMatchers("/api/**", "/actuator/health", "/actuator/info",
                            "/v3/api-docs", "/v3/api-docs/**", "/swagger-ui.html", "/swagger-ui/**")
                            .hasRole("ADMIN");
                    routes.anyRequest().denyAll();
                })
                .build();
    }

    private static void writeError(JsonMapper json, HttpServletRequest request, HttpServletResponse response,
            HttpStatus status) throws IOException {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        String message = status == HttpStatus.UNAUTHORIZED
                ? "Autenticación requerida o inválida" : "Acceso no autorizado";
        json.writeValue(response.getOutputStream(),
                new ErrorResponse(status.value(), new Date(), message, request.getRequestURI()));
    }

    private static List<String> commaSeparatedValues(String configuredValues) {
        return Arrays.stream(configuredValues.split(",")).map(String::trim).filter(StringUtils::hasText).toList();
    }
}
