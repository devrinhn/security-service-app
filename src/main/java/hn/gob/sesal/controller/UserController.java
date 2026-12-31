package hn.gob.sesal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.gob.sesal.adapter.IUserAdapter;
import hn.gob.sesal.request.UserRequest;
import hn.gob.sesal.response.UserCreationResponse;
import hn.gob.sesal.response.UserResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private IUserAdapter adapter;

    @GetMapping("/active/{active}")
    public ResponseEntity<List<UserResponse>> getByActive(
            @PathVariable("active") boolean active) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active));
    }

    @GetMapping("/page/{active}/{page}/{size}")
    public ResponseEntity<PageResponse<UserResponse>> getByActive(
            @PathVariable("active") boolean active,
            @PathVariable("page") @PositiveOrZero int page,
            @PathVariable("size") @Positive @Max(100) int size) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active, page, size));
    }

    @GetMapping("/{userName}")
    public ResponseEntity<UserResponse> getById(@PathVariable("userName") String userName) throws Exception {
        return ResponseEntity.ok(adapter.getById(userName));
    }

    @PostMapping
    public ResponseEntity<UserCreationResponse> create(
            @Validated(UserRequest.Create.class) @RequestBody UserRequest request) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED)
                .cacheControl(CacheControl.noStore())
                .body(adapter.create(request));
    }

    @PutMapping("/{userName}")
    public ResponseEntity<SuccessResponse<String>> update(
            @PathVariable("userName") String userName,
            @Valid @RequestBody UserRequest request) throws Exception {
        return ResponseEntity.ok(adapter.update(userName, request));
    }
}
