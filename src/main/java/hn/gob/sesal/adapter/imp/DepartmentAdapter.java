package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IDepartmentAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.DepartmentMapper;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.DepartmentResponse;
import hn.gob.sesal.service.IDepartmentService;

@Component
@Transactional(readOnly = true)
public class DepartmentAdapter implements IDepartmentAdapter {

    @Autowired
    private IDepartmentService service;

    @Autowired
    private DepartmentMapper mapper;

    @Override
    public DepartmentResponse getById(String id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<DepartmentResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<DepartmentResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("name", "id"))));
    }
}
