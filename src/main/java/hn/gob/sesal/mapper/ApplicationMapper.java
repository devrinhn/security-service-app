package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Application;
import hn.gob.sesal.request.ApplicationRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ApplicationResponse;

@Component
public class ApplicationMapper {

    public Application toEntity(ApplicationRequest request, boolean create) {
        return Application.builder()
                .code(create ? request.code() : null)
                .applicationNumber(request.application_number())
                .name(request.name())
                .description(request.description())
                .initials(request.initials())
                .createdBy(create ? request.user_id() : null)
                .active(create ? Boolean.TRUE : request.active())
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public ApplicationResponse toResponse(Application entity) {
        return new ApplicationResponse(
                entity.getCode(),
                entity.getApplicationNumber(),
                entity.getName(),
                entity.getDescription(),
                entity.getInitials(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<ApplicationResponse> toResponses(List<Application> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<ApplicationResponse> toPageResponse(Page<Application> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
