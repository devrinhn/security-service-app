package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Municipality;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.MunicipalityResponse;

@Component
public class MunicipalityMapper {

    public MunicipalityResponse toResponse(Municipality entity) {
        return new MunicipalityResponse(
                entity.getId().getMunicipalityId(),
                entity.getId().getDepartmentId(),
                entity.getName(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<MunicipalityResponse> toResponses(List<Municipality> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<MunicipalityResponse> toPageResponse(Page<Municipality> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
