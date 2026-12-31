package hn.gob.sesal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.gob.sesal.adapter.IUserActiveDirectoryAdapter;
import hn.gob.sesal.request.UserActiveDirectoryRequest;
import hn.gob.sesal.response.UserActiveDirectoryResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/users-active-directory")
public class UserActiveDirectoryController {

    @Autowired
    private IUserActiveDirectoryAdapter adapter;

    @GetMapping("/active/{active}")
    public ResponseEntity<List<UserActiveDirectoryResponse>> getByActive(
            @PathVariable("active") boolean active) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active));
    }

    @GetMapping("/page/{active}/{page}/{size}")
    public ResponseEntity<PageResponse<UserActiveDirectoryResponse>> getByActive(
            @PathVariable("active") boolean active,
            @PathVariable("page") @PositiveOrZero int page,
            @PathVariable("size") @Positive @Max(100) int size) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active, page, size));
    }

    @GetMapping("/{userName}")
    public ResponseEntity<UserActiveDirectoryResponse> getById(@PathVariable("userName") String userName) throws Exception {
        return ResponseEntity.ok(adapter.getById(userName));
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<String>> create(
            @Valid @RequestBody UserActiveDirectoryRequest request) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(adapter.create(request));
    }
}
