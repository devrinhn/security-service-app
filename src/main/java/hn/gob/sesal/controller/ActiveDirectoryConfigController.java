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

import hn.gob.sesal.adapter.IActiveDirectoryConfigAdapter;
import hn.gob.sesal.request.ActiveDirectoryConfigRequest;
import hn.gob.sesal.response.ActiveDirectoryConfigResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/active-directory-configs")
public class ActiveDirectoryConfigController {

    @Autowired
    private IActiveDirectoryConfigAdapter adapter;

    @GetMapping("/active/{active}")
    public ResponseEntity<List<ActiveDirectoryConfigResponse>> getByActive(
            @PathVariable("active") boolean active) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active));
    }

    @GetMapping("/page/{active}/{page}/{size}")
    public ResponseEntity<PageResponse<ActiveDirectoryConfigResponse>> getByActive(
            @PathVariable("active") boolean active,
            @PathVariable("page") @PositiveOrZero int page,
            @PathVariable("size") @Positive @Max(100) int size) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active, page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActiveDirectoryConfigResponse> getById(@PathVariable("id") Integer id) throws Exception {
        return ResponseEntity.ok(adapter.getById(id));
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<Integer>> create(
            @Valid @RequestBody ActiveDirectoryConfigRequest request) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(adapter.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<Integer>> update(
            @PathVariable("id") Integer id,
            @Valid @RequestBody ActiveDirectoryConfigRequest request) throws Exception {
        return ResponseEntity.ok(adapter.update(id, request));
    }
}
