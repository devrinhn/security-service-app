package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Institution;
import hn.gob.sesal.request.InstitutionRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.InstitutionResponse;

@Component
public class InstitutionMapper {

    public Institution toEntity(InstitutionRequest request, boolean create) {
        return Institution.builder()
                .name(request.name())
                .initials(request.initials())
                .description(request.description())
                .createdBy(create ? request.user_id() : null)
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public InstitutionResponse toResponse(Institution entity) {
        return new InstitutionResponse(
                entity.getId(),
                entity.getName(),
                entity.getInitials(),
                entity.getDescription(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<InstitutionResponse> toResponses(List<Institution> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<InstitutionResponse> toPageResponse(Page<Institution> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
