package hn.gob.sesal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.gob.sesal.adapter.IApplicationMenuUserAdapter;
import hn.gob.sesal.model.ApplicationMenuUserId;
import hn.gob.sesal.request.ApplicationMenuUserRequest;
import hn.gob.sesal.request.ApplicationMenuUserUpdateRequest;
import hn.gob.sesal.response.ApplicationMenuUserResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/application-menu-users")
public class ApplicationMenuUserController {

    @Autowired
    private IApplicationMenuUserAdapter adapter;

    @GetMapping("/active/{active}")
    public ResponseEntity<List<ApplicationMenuUserResponse>> getByActive(
            @PathVariable("active") boolean active) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active));
    }

    @GetMapping("/page/{active}/{page}/{size}")
    public ResponseEntity<PageResponse<ApplicationMenuUserResponse>> getByActive(
            @PathVariable("active") boolean active,
            @PathVariable("page") @PositiveOrZero int page,
            @PathVariable("size") @Positive @Max(100) int size) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active, page, size));
    }

    @GetMapping("/{userName}/{applicationCode}/{menuId}")
    public ResponseEntity<ApplicationMenuUserResponse> getById(
            @PathVariable("userName") String userName,
            @PathVariable("applicationCode") String applicationCode,
            @PathVariable("menuId") Integer menuId) throws Exception {
        return ResponseEntity.ok(adapter.getById(new ApplicationMenuUserId(userName, menuId, applicationCode)));
    }

    @PutMapping("/{userName}/{applicationCode}/{menuId}")
    public ResponseEntity<SuccessResponse<ApplicationMenuUserId>> update(
            @PathVariable("userName") String userName,
            @PathVariable("applicationCode") String applicationCode,
            @PathVariable("menuId") Integer menuId,
            @Valid @RequestBody ApplicationMenuUserUpdateRequest request) throws Exception {
        return ResponseEntity.ok(adapter.update(new ApplicationMenuUserId(userName, menuId, applicationCode), request));
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<ApplicationMenuUserId>> create(
            @Valid @RequestBody ApplicationMenuUserRequest request) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(adapter.create(request));
    }
}
