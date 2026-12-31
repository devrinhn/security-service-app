package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.DepartmentOffice;
import hn.gob.sesal.model.Unit;
import hn.gob.sesal.request.DepartmentOfficeRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.DepartmentOfficeResponse;

@Component
public class DepartmentOfficeMapper {

    public DepartmentOffice toEntity(DepartmentOfficeRequest request, boolean create) {
        return DepartmentOffice.builder()
                .name(request.name())
                .initials(request.initials())
                .description(request.description())
                .unit(Unit.builder().id(request.unit_id()).build())
                .createdBy(create ? request.user_id() : null)
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public DepartmentOfficeResponse toResponse(DepartmentOffice entity) {
        return new DepartmentOfficeResponse(
                entity.getId(),
                entity.getUnit().getId(),
                entity.getName(),
                entity.getInitials(),
                entity.getDescription(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<DepartmentOfficeResponse> toResponses(List<DepartmentOffice> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<DepartmentOfficeResponse> toPageResponse(Page<DepartmentOffice> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
