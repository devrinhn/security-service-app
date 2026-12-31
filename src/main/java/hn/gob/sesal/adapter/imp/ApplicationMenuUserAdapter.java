package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IApplicationMenuUserAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.ApplicationMenuUserMapper;
import hn.gob.sesal.model.ApplicationMenuId;
import hn.gob.sesal.model.ApplicationMenuUserId;
import hn.gob.sesal.request.ApplicationMenuUserRequest;
import hn.gob.sesal.request.ApplicationMenuUserUpdateRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ApplicationMenuUserResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IApplicationMenuService;
import hn.gob.sesal.service.IApplicationMenuUserService;
import hn.gob.sesal.service.IUserService;

@Component
@Transactional(readOnly = true)
public class ApplicationMenuUserAdapter implements IApplicationMenuUserAdapter {

    @Autowired
    private IApplicationMenuUserService service;

    @Autowired
    private ApplicationMenuUserMapper mapper;

    @Autowired
    private IUserService userService;

    @Autowired
    private IApplicationMenuService applicationMenuService;

    @Override
    public ApplicationMenuUserResponse getById(ApplicationMenuUserId id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<ApplicationMenuUserResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<ApplicationMenuUserResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("id.userName", "id.applicationCode", "id.menuId"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<ApplicationMenuUserId> update(ApplicationMenuUserId id, ApplicationMenuUserUpdateRequest request)
            throws Exception {
        if (service.update(id, request.active(), request.user_id()) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<ApplicationMenuUserId> create(ApplicationMenuUserRequest request) throws Exception {
        if (service.existsById(new ApplicationMenuUserId(request.user_name(), request.menu_id(), request.application_code()))) {
            throw new IllegalArgumentException("Ya existe un registro con ese identificador");
        }
        var user = userService.getById(request.user_name());
        if (user == null) {
            throw new ResourceNotFoundException("El usuario no existe.");
        }
        var menu = applicationMenuService.getById(new ApplicationMenuId(request.menu_id(), request.application_code()));
        if (menu == null) {
            throw new ResourceNotFoundException("El menú no existe.");
        }
        var saved = service.create(mapper.toEntity(request, user, menu));
        return new SuccessResponse<>(saved.getId(), 201, "Registro creado correctamente");
    }
}
