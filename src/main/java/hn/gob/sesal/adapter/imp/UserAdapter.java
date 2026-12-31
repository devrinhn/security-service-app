package hn.gob.sesal.adapter.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.adapter.IUserAdapter;
import hn.gob.sesal.exceptions.ResourceNotFoundException;
import hn.gob.sesal.mapper.UserMapper;
import hn.gob.sesal.request.UserRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.UserCreationResponse;
import hn.gob.sesal.response.UserResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.service.IEmployeeService;
import hn.gob.sesal.service.IUserService;

@Component
@Transactional(readOnly = true)
public class UserAdapter implements IUserAdapter {

    @Autowired
    private IUserService service;

    @Autowired
    private UserMapper mapper;

    @Autowired
    private IEmployeeService employeeService;

    @Override
    public UserResponse getById(String id) throws Exception {
        var entity = service.getById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<UserResponse> getByActive(boolean active) throws Exception {
        return mapper.toResponses(service.getByActive(active));
    }

    @Override
    public PageResponse<UserResponse> getByActive(boolean active, int page, int size) throws Exception {
        return mapper.toPageResponse(
                service.getByActive(
                        active,
                        PageRequest.of(page, size, Sort.by("userName"))));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserCreationResponse create(UserRequest request) throws Exception {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || authentication.getAuthorities().stream().noneMatch(
                        authority -> "ROLE_ADMIN".equals(authority.getAuthority()))) {
            throw new AccessDeniedException("Se requiere el rol de administrador para registrar usuarios.");
        }
        if (service.existsById(request.user_name())) {
            throw new IllegalArgumentException("Ya existe un registro con ese identificador");
        }
        if (!employeeService.existsById(request.employee_id())) {
            throw new ResourceNotFoundException("El empleado no existe.");
        }
        var user = mapper.toEntity(request, true);
        String temporaryPassword = service.createWithInitialPassword(user);
        return new UserCreationResponse(user.getUserName(), 201,
                "Registro creado correctamente", temporaryPassword);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SuccessResponse<String> update(String id, UserRequest request) throws Exception {
        if (!employeeService.existsById(request.employee_id())) {
            throw new ResourceNotFoundException("El empleado no existe.");
        }
        var changes = mapper.toEntity(request, false);
        if (service.update(changes, id) == 204) {
            throw new ResourceNotFoundException("Registro no encontrado.");
        }
        return new SuccessResponse<>(id, 200, "Registro actualizado correctamente");
    }
}
