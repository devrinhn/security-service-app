package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IUnitAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.UnitMapper;
import hn.gob.sesal.request.UnitRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.UnitResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IInstitutionService;
import hn.gob.sesal.service.IUnitService;

@Component
@Transactional(readOnly = true)
public class UnitAdapter implements IUnitAdapter {

    @Autowired
    private IUnitService service;

    @Autowired
    private UnitMapper mapper;

    @Autowired
    private IInstitutionService institutionService;

    @Override
    public UnitResponse getById(Integer id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<UnitResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<UnitResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("name", "id"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> create(UnitRequest request) throws Exception {
        if (!institutionService.existsById(request.institution_id())) {
            throw new ResourceNotFoundException("La institución no existe.");
        }
        var saved = service.create(mapper.toEntity(request, true));
        return new SuccessResponse<>(saved.getId(), 201, "Registro creado correctamente");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> update(Integer id, UnitRequest request) throws Exception {
        if (!institutionService.existsById(request.institution_id())) {
            throw new ResourceNotFoundException("La institución no existe.");
        }
        var changes = mapper.toEntity(request, false);
        if (service.update(changes, id) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }
}
