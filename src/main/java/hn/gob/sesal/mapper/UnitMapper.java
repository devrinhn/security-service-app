package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Institution;
import hn.gob.sesal.model.Unit;
import hn.gob.sesal.request.UnitRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.UnitResponse;

@Component
public class UnitMapper {

    public Unit toEntity(UnitRequest request, boolean create) {
        return Unit.builder()
                .name(request.name())
                .initials(request.initials())
                .description(request.description())
                .institution(Institution.builder().id(request.institution_id()).build())
                .createdBy(create ? request.user_id() : null)
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public UnitResponse toResponse(Unit entity) {
        return new UnitResponse(
                entity.getId(),
                entity.getInstitution().getId(),
                entity.getName(),
                entity.getInitials(),
                entity.getDescription(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<UnitResponse> toResponses(List<Unit> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<UnitResponse> toPageResponse(Page<Unit> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
