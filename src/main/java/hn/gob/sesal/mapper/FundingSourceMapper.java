package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.FundingSource;
import hn.gob.sesal.request.FundingSourceRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.FundingSourceResponse;

@Component
public class FundingSourceMapper {

    public FundingSource toEntity(FundingSourceRequest request, boolean create) {
        return FundingSource.builder()
                .name(request.name())
                .initials(request.initials())
                .description(request.description())
                .createdBy(create ? request.user_id() : null)
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public FundingSourceResponse toResponse(FundingSource entity) {
        return new FundingSourceResponse(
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

    public List<FundingSourceResponse> toResponses(List<FundingSource> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<FundingSourceResponse> toPageResponse(Page<FundingSource> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
