package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IApplicationAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.ApplicationMapper;
import hn.gob.sesal.mapper.ApplicationMenuMapper;
import hn.gob.sesal.model.ApplicationMenuUser;
import hn.gob.sesal.response.ApplicationNavigationResponse;
import hn.gob.sesal.request.ApplicationRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ApplicationResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IApplicationService;
import hn.gob.sesal.service.IApplicationMenuUserService;

@Component
@Transactional(readOnly = true)
public class ApplicationAdapter implements IApplicationAdapter {

    @Autowired
    private IApplicationService service;

    @Autowired
    private ApplicationMapper mapper;

    @Autowired
    private IApplicationMenuUserService applicationMenuUserService;

    @Autowired
    private ApplicationMenuMapper applicationMenuMapper;

    @Override
    public ApplicationNavigationResponse getNavigation(Jwt jwt) {
        String applicationCode = jwt.getClaimAsString("application_code");
        if (!StringUtils.hasText(applicationCode) || !jwt.getAudience().contains(applicationCode)) {
            throw new AccessDeniedException("El token no identifica una aplicación autorizada.");
        }
        var grants = applicationMenuUserService.getAuthorized(jwt.getSubject(), applicationCode);
        if (grants.isEmpty()) {
            throw new AccessDeniedException("Acceso no autorizado a la aplicación.");
        }
        var menus = grants.stream().map(ApplicationMenuUser::getApplicationMenu).toList();
        return new ApplicationNavigationResponse(
                mapper.toResponse(menus.getFirst().getApplication()),
                applicationMenuMapper.toNavigation(menus));
    }

    @Override
    public ApplicationResponse getById(String id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<ApplicationResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<ApplicationResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("name", "code"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<String> create(ApplicationRequest request) throws Exception {
        if (service.existsById(request.code())) {
            throw new IllegalArgumentException("Ya existe un registro con ese identificador");
        }
        var saved = service.create(mapper.toEntity(request, true));
        return new SuccessResponse<>(saved.getCode(), 201, "Registro creado correctamente");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<String> update(String id, ApplicationRequest request) throws Exception {
        var changes = mapper.toEntity(request, false);
        if (service.update(changes, id) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }
}
