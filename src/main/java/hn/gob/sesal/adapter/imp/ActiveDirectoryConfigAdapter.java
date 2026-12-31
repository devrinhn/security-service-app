package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IActiveDirectoryConfigAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.ActiveDirectoryConfigMapper;
import hn.gob.sesal.request.ActiveDirectoryConfigRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ActiveDirectoryConfigResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IActiveDirectoryConfigService;

@Component
@Transactional(readOnly = true)
public class ActiveDirectoryConfigAdapter implements IActiveDirectoryConfigAdapter {

    @Autowired
    private IActiveDirectoryConfigService service;

    @Autowired
    private ActiveDirectoryConfigMapper mapper;

    @Override
    public ActiveDirectoryConfigResponse getById(Integer id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<ActiveDirectoryConfigResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<ActiveDirectoryConfigResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("name", "id"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> create(ActiveDirectoryConfigRequest request) throws Exception {
        var saved = service.create(mapper.toEntity(request, true));
        return new SuccessResponse<>(saved.getId(), 201, "Registro creado correctamente");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> update(Integer id, ActiveDirectoryConfigRequest request) throws Exception {
        var changes = mapper.toEntity(request, false);
        if (service.update(changes, id) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }
}
