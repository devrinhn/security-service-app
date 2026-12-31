package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.ApplicationMenu;
import hn.gob.sesal.model.ApplicationMenuUser;
import hn.gob.sesal.model.ApplicationMenuUserId;
import hn.gob.sesal.model.User;
import hn.gob.sesal.request.ApplicationMenuUserRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ApplicationMenuUserResponse;

@Component
public class ApplicationMenuUserMapper {

    public ApplicationMenuUser toEntity(ApplicationMenuUserRequest request, User user, ApplicationMenu menu) {
        return ApplicationMenuUser.builder()
                .id(new ApplicationMenuUserId(request.user_name(), request.menu_id(), request.application_code()))
                .user(user)
                .applicationMenu(menu)
                .createdBy(request.user_id())
                .build();
    }

    public ApplicationMenuUserResponse toResponse(ApplicationMenuUser entity) {
        return new ApplicationMenuUserResponse(
                entity.getId().getUserName(),
                entity.getId().getMenuId(),
                entity.getId().getApplicationCode(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<ApplicationMenuUserResponse> toResponses(List<ApplicationMenuUser> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<ApplicationMenuUserResponse> toPageResponse(Page<ApplicationMenuUser> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
