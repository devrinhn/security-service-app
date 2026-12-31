package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Position;
import hn.gob.sesal.request.PositionRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.PositionResponse;

@Component
public class PositionMapper {

    public Position toEntity(PositionRequest request, boolean create) {
        return Position.builder()
                .name(request.name())
                .description(request.description())
                .createdBy(create ? request.user_id() : null)
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public PositionResponse toResponse(Position entity) {
        return new PositionResponse(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<PositionResponse> toResponses(List<Position> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<PositionResponse> toPageResponse(Page<Position> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
