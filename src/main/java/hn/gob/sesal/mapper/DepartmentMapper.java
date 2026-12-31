package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Department;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.DepartmentResponse;

@Component
public class DepartmentMapper {

    public DepartmentResponse toResponse(Department entity) {
        return new DepartmentResponse(
                entity.getId(),
                entity.getName(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<DepartmentResponse> toResponses(List<Department> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<DepartmentResponse> toPageResponse(Page<Department> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
