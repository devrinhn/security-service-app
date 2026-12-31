package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IApplicationMenuAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.ApplicationMenuMapper;
import hn.gob.sesal.model.ApplicationMenuId;
import hn.gob.sesal.request.ApplicationMenuRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ApplicationMenuResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IApplicationService;
import hn.gob.sesal.service.IApplicationMenuService;

@Component
@Transactional(readOnly = true)
public class ApplicationMenuAdapter implements IApplicationMenuAdapter {

    @Autowired
    private IApplicationMenuService service;

    @Autowired
    private ApplicationMenuMapper mapper;

    @Autowired
    private IApplicationService applicationService;

    @Override
    public ApplicationMenuResponse getById(ApplicationMenuId id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<ApplicationMenuResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<ApplicationMenuResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("title", "id.applicationCode", "id.id"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<ApplicationMenuId> create(ApplicationMenuRequest request) throws Exception {
        if (service.existsById(new ApplicationMenuId(request.id(), request.application_code()))) {
            throw new IllegalArgumentException("Ya existe un registro con ese identificador");
        }
        if (!applicationService.existsById(request.application_code())) {
            throw new ResourceNotFoundException("La aplicación no existe.");
        }
        validateParent(request);
        var saved = service.create(mapper.toEntity(request, true));
        return new SuccessResponse<>(saved.getId(), 201, "Registro creado correctamente");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<ApplicationMenuId> update(ApplicationMenuId id, ApplicationMenuRequest request) throws Exception {
        validateParent(request);
        var changes = mapper.toEntity(request, false);
        if (service.update(changes, id) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }

    private void validateParent(ApplicationMenuRequest request) {
        if (request.parent_id() != null
                && !service.existsById(new ApplicationMenuId(request.parent_id(), request.parent_application_code()))) {
            throw new ResourceNotFoundException("El menú padre no existe.");
        }
    }
}
