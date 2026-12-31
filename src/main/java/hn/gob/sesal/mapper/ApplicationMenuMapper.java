package hn.gob.sesal.mapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Application;
import hn.gob.sesal.model.ApplicationMenu;
import hn.gob.sesal.model.ApplicationMenuId;
import hn.gob.sesal.request.ApplicationMenuRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.ApplicationNavigationResponse.Menu;
import hn.gob.sesal.response.ApplicationMenuResponse;

@Component
public class ApplicationMenuMapper {

    public ApplicationMenu toEntity(ApplicationMenuRequest request, boolean create) {
        return ApplicationMenu.builder()
                .id(create ? new ApplicationMenuId(request.id(), request.application_code()) : null)
                .application(create ? Application.builder().code(request.application_code()).build() : null)
                .path(request.path())
                .title(request.title())
                .icon(request.icon())
                .cssClass(request.css_class())
                .extraLink(request.extra_link())
                .label(request.label())
                .labelClass(request.label_class())
                .parentId(request.parent_id())
                .parentApplicationCode(request.parent_application_code())
                .parent(request.parent_id() == null ? null
                        : ApplicationMenu.builder()
                                .id(new ApplicationMenuId(request.parent_id(), request.parent_application_code()))
                                .build())
                .createdBy(create ? request.user_id() : null)
                .active(create ? Boolean.TRUE : request.active())
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public ApplicationMenuResponse toResponse(ApplicationMenu entity) {
        return new ApplicationMenuResponse(
                entity.getId().getId(),
                entity.getId().getApplicationCode(),
                entity.getPath(),
                entity.getTitle(),
                entity.getIcon(),
                entity.getCssClass(),
                entity.getExtraLink(),
                entity.getLabel(),
                entity.getLabelClass(),
                entity.getParentId(),
                entity.getParentApplicationCode(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<Menu> toNavigation(List<ApplicationMenu> entities) {
        List<ApplicationMenu> roots = new ArrayList<>();
        Map<ApplicationMenuId, List<ApplicationMenu>> children = new HashMap<>();
        for (var entity : entities) {
            if (entity.getParentId() == null) {
                roots.add(entity);
            } else {
                var parentId = new ApplicationMenuId(entity.getParentId(), entity.getParentApplicationCode());
                children.computeIfAbsent(parentId, id -> new ArrayList<>()).add(entity);
            }
        }
        return roots.stream().map(entity -> toNavigationMenu(entity, children)).toList();
    }

    private Menu toNavigationMenu(ApplicationMenu entity, Map<ApplicationMenuId, List<ApplicationMenu>> children) {
        var submenus = children.getOrDefault(entity.getId(), List.of()).stream()
                .map(child -> toNavigationMenu(child, children))
                .toList();
        return new Menu(entity.getId().getId(), entity.getTitle(), entity.getIcon(), entity.getPath(),
                entity.getCssClass(), entity.getExtraLink(), entity.getLabel(), entity.getLabelClass(), submenus);
    }

    public List<ApplicationMenuResponse> toResponses(List<ApplicationMenu> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<ApplicationMenuResponse> toPageResponse(Page<ApplicationMenu> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
