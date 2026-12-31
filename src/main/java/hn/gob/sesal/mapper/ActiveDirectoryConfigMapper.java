package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.ActiveDirectoryConfig;
import hn.gob.sesal.request.ActiveDirectoryConfigRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ActiveDirectoryConfigResponse;

@Component
public class ActiveDirectoryConfigMapper {

    public ActiveDirectoryConfig toEntity(ActiveDirectoryConfigRequest request, boolean create) {
        return ActiveDirectoryConfig.builder()
                .name(request.name())
                .domain(request.domain())
                .host(request.host())
                .port(request.port())
                .baseDn(request.base_dn())
                .bindDn(request.bind_dn())
                .bindPasswordSecret(request.bind_password_secret())
                .userSearchBase(request.user_search_base())
                .userSearchFilter(request.user_search_filter())
                .useSsl(request.use_ssl())
                .createdBy(create ? request.user_id() : null)
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public ActiveDirectoryConfigResponse toResponse(ActiveDirectoryConfig entity) {
        return new ActiveDirectoryConfigResponse(
                entity.getId(),
                entity.getName(),
                entity.getDomain(),
                entity.getHost(),
                entity.getPort(),
                entity.getBaseDn(),
                entity.getBindDn(),
                entity.getUserSearchBase(),
                entity.getUserSearchFilter(),
                entity.getUseSsl(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<ActiveDirectoryConfigResponse> toResponses(List<ActiveDirectoryConfig> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<ActiveDirectoryConfigResponse> toPageResponse(Page<ActiveDirectoryConfig> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
