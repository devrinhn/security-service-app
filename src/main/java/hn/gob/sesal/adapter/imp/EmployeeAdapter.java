package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IEmployeeAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.EmployeeMapper;
import hn.gob.sesal.model.MunicipalityId;
import hn.gob.sesal.request.EmployeeRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.EmployeeResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IDepartmentOfficeService;
import hn.gob.sesal.service.IEmployeeService;
import hn.gob.sesal.service.IFundingSourceService;
import hn.gob.sesal.service.IMunicipalityService;
import hn.gob.sesal.service.IPositionService;

@Component
@Transactional(readOnly = true)
public class EmployeeAdapter implements IEmployeeAdapter {

    @Autowired
    private IEmployeeService service;

    @Autowired
    private EmployeeMapper mapper;

    @Autowired
    private IDepartmentOfficeService departmentOfficeService;

    @Autowired
    private IPositionService positionService;

    @Autowired
    private IFundingSourceService fundingSourceService;

    @Autowired
    private IMunicipalityService municipalityService;

    @Override
    public EmployeeResponse getById(Integer id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<EmployeeResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<EmployeeResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("name", "id"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> create(EmployeeRequest request) throws Exception {
        validateReferences(request);
        var saved = service.create(mapper.toEntity(request, true));
        return new SuccessResponse<>(saved.getId(), 201, "Registro creado correctamente");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<Integer> update(Integer id, EmployeeRequest request) throws Exception {
        validateReferences(request);
        var changes = mapper.toEntity(request, false);
        if (service.update(changes, id) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }

    private void validateReferences(EmployeeRequest request) {
        if (!departmentOfficeService.existsById(request.department_office_id())) {
            throw new ResourceNotFoundException("La oficina no existe.");
        }
        if (!positionService.existsById(request.position_id())) {
            throw new ResourceNotFoundException("El puesto no existe.");
        }
        if (!fundingSourceService.existsById(request.funding_source_id())) {
            throw new ResourceNotFoundException("La fuente de financiamiento no existe.");
        }
        var municipalityId = new MunicipalityId(request.municipality_id(), request.department_id());
        if (!municipalityService.existsById(municipalityId)) {
            throw new ResourceNotFoundException("El municipio no existe.");
        }
    }
}
