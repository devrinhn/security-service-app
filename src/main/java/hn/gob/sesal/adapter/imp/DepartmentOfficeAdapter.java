package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IDepartmentOfficeAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.DepartmentOfficeMapper;
import hn.gob.sesal.request.DepartmentOfficeRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.DepartmentOfficeResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IDepartmentOfficeService;
import hn.gob.sesal.service.IUnitService;

@Component
@Transactional(readOnly = true)
public class DepartmentOfficeAdapter implements IDepartmentOfficeAdapter {

    @Autowired
    private IDepartmentOfficeService service;

    @Autowired
    private DepartmentOfficeMapper mapper;

    @Autowired
    private IUnitService unitService;

    @Override
    public DepartmentOfficeResponse getById(Integer id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<DepartmentOfficeResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<DepartmentOfficeResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("name", "id"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> create(DepartmentOfficeRequest request) throws Exception {
        if (!unitService.existsById(request.unit_id())) {
            throw new ResourceNotFoundException("La unidad no existe.");
        }
        var saved = service.create(mapper.toEntity(request, true));
        return new SuccessResponse<>(saved.getId(), 201, "Registro creado correctamente");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> update(Integer id, DepartmentOfficeRequest request) throws Exception {
        if (!unitService.existsById(request.unit_id())) {
            throw new ResourceNotFoundException("La unidad no existe.");
        }
        var changes = mapper.toEntity(request, false);
        if (service.update(changes, id) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }
}
