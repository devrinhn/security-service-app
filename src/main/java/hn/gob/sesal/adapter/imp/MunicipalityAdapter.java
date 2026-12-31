package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IMunicipalityAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.MunicipalityMapper;
import hn.gob.sesal.model.MunicipalityId;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.MunicipalityResponse;
import hn.gob.sesal.service.IMunicipalityService;

@Component
@Transactional(readOnly = true)
public class MunicipalityAdapter implements IMunicipalityAdapter {

    @Autowired
    private IMunicipalityService service;

    @Autowired
    private MunicipalityMapper mapper;

    @Override
    public MunicipalityResponse getById(MunicipalityId id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<MunicipalityResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<MunicipalityResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("name", "id.departmentId", "id.municipalityId"))));
    }
}
