package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.ActiveDirectoryConfig;
import hn.gob.sesal.model.User;
import hn.gob.sesal.model.UserActiveDirectory;
import hn.gob.sesal.request.UserActiveDirectoryRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.UserActiveDirectoryResponse;

@Component
public class UserActiveDirectoryMapper {

    public UserActiveDirectory toEntity(UserActiveDirectoryRequest request,
            ActiveDirectoryConfig activeDirectoryConfig) {
        return UserActiveDirectory.builder()
                .userName(request.user_name())
                .user(User.builder().userName(request.user_name()).build())
                .activeDirectoryConfig(activeDirectoryConfig)
                .objectGuid(request.object_guid())
                .samAccountName(request.sam_account_name())
                .userPrincipalName(request.user_principal_name())
                .distinguishedName(request.distinguished_name())
                .createdBy(request.user_id())
                .build();
    }

    public UserActiveDirectoryResponse toResponse(UserActiveDirectory entity) {
        return new UserActiveDirectoryResponse(
                entity.getUserName(),
                entity.getActiveDirectoryConfig().getId(),
                entity.getActiveDirectoryConfig().getDomain(),
                entity.getObjectGuid(),
                entity.getSamAccountName(),
                entity.getUserPrincipalName(),
                entity.getDistinguishedName(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<UserActiveDirectoryResponse> toResponses(List<UserActiveDirectory> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<UserActiveDirectoryResponse> toPageResponse(Page<UserActiveDirectory> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
