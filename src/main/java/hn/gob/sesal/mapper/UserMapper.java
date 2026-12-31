package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.Employee;
import hn.gob.sesal.model.User;
import hn.gob.sesal.request.UserRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.UserResponse;

@Component
public class UserMapper {

    public User toEntity(UserRequest request, boolean create) {
        return User.builder()
                .userName(create ? request.user_name() : null)
                .email(request.email())
                .phone(request.phone())
                .useActiveDirectory(request.use_active_directory())
                .employee(Employee.builder().id(request.employee_id()).build())
                .createdBy(create ? request.user_id() : null)
                .active(create ? Boolean.TRUE : request.active())
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public UserResponse toResponse(User entity) {
        return new UserResponse(
                entity.getUserName(),
                entity.getEmployee().getId(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getUseActiveDirectory(),
                entity.getForcePasswordChange(),
                entity.getPasswordChangedAt(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<UserResponse> toResponses(List<User> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<UserResponse> toPageResponse(Page<User> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
