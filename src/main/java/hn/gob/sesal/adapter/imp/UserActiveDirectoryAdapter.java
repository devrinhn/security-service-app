package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IUserActiveDirectoryAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.UserActiveDirectoryMapper;
import hn.gob.sesal.request.UserActiveDirectoryRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.UserActiveDirectoryResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IActiveDirectoryConfigService;
import hn.gob.sesal.service.IUserService;
import hn.gob.sesal.service.IUserActiveDirectoryService;

@Component
@Transactional(readOnly = true)
public class UserActiveDirectoryAdapter implements IUserActiveDirectoryAdapter {

    @Autowired
    private IUserActiveDirectoryService service;

    @Autowired
    private UserActiveDirectoryMapper mapper;

    @Autowired
    private IUserService userService;

    @Autowired
    private IActiveDirectoryConfigService activeDirectoryConfigService;

    @Override
    public UserActiveDirectoryResponse getById(String id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<UserActiveDirectoryResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<UserActiveDirectoryResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("userName"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<String> create(UserActiveDirectoryRequest request) throws Exception {
        if (service.existsById(request.user_name())) {
            throw new IllegalArgumentException("Ya existe un registro con ese identificador");
        }
        if (!userService.existsById(request.user_name())) {
            throw new ResourceNotFoundException("El usuario no existe.");
        }
        var activeDirectoryConfig = activeDirectoryConfigService.getById(request.active_directory_config_id());
        if (activeDirectoryConfig == null) {
            throw new ResourceNotFoundException("La configuración de directorio no existe.");
        }
        var saved = service.create(mapper.toEntity(request, activeDirectoryConfig));
        return new SuccessResponse<>(saved.getUserName(), 201, "Registro creado correctamente");
    }
}
