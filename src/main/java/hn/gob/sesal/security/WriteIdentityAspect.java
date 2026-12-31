package hn.gob.sesal.security;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import hn.gob.sesal.request.ActiveDirectoryConfigRequest;
import hn.gob.sesal.request.ApplicationMenuRequest;
import hn.gob.sesal.request.ApplicationMenuUserRequest;
import hn.gob.sesal.request.ApplicationMenuUserUpdateRequest;
import hn.gob.sesal.request.ApplicationRequest;
import hn.gob.sesal.request.DepartmentOfficeRequest;
import hn.gob.sesal.request.EmployeeRequest;
import hn.gob.sesal.request.FundingSourceRequest;
import hn.gob.sesal.request.InstitutionRequest;
import hn.gob.sesal.request.PositionRequest;
import hn.gob.sesal.request.UnitRequest;
import hn.gob.sesal.request.UserActiveDirectoryRequest;
import hn.gob.sesal.request.UserRequest;

@Aspect
@Component
public class WriteIdentityAspect {

    @Before("""
            execution(public * hn.gob.sesal.adapter.imp.*Adapter.create(hn.gob.sesal.request.*))
            || execution(public * hn.gob.sesal.adapter.imp.*Adapter.update(*, hn.gob.sesal.request.*))
            """)
    public void validateWriteIdentity(JoinPoint operation) {
        Object[] arguments = operation.getArgs();
        String requestedUserId = switch (arguments[arguments.length - 1]) {
            case ActiveDirectoryConfigRequest request -> request.user_id();
            case ApplicationMenuRequest request -> request.user_id();
            case ApplicationMenuUserRequest request -> request.user_id();
            case ApplicationMenuUserUpdateRequest request -> request.user_id();
            case ApplicationRequest request -> request.user_id();
            case DepartmentOfficeRequest request -> request.user_id();
            case EmployeeRequest request -> request.user_id();
            case FundingSourceRequest request -> request.user_id();
            case InstitutionRequest request -> request.user_id();
            case PositionRequest request -> request.user_id();
            case UnitRequest request -> request.user_id();
            case UserActiveDirectoryRequest request -> request.user_id();
            case UserRequest request -> request.user_id();
            case null, default -> throw new IllegalArgumentException("Solicitud de escritura inválida");
        };

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new AuthenticationCredentialsNotFoundException("Se requiere autenticación válida");
        }

        String userName = authentication.getName();
        if (userName == null || userName.isBlank()) {
            throw new AuthenticationCredentialsNotFoundException("La autenticación no identifica al usuario");
        }
        if (!userName.equals(requestedUserId)) {
            throw new AccessDeniedException("La cuenta indicada no coincide con la cuenta autenticada");
        }
    }
}
