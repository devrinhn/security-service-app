package hn.gob.sesal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.gob.sesal.adapter.IApplicationAdapter;
import hn.gob.sesal.request.ApplicationRequest;
import hn.gob.sesal.response.ApplicationResponse;
import hn.gob.sesal.response.ApplicationNavigationResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private IApplicationAdapter adapter;

    @GetMapping("/active/{active}")
    public ResponseEntity<List<ApplicationResponse>> getByActive(
            @PathVariable("active") boolean active) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active));
    }

    @GetMapping("/page/{active}/{page}/{size}")
    public ResponseEntity<PageResponse<ApplicationResponse>> getByActive(
            @PathVariable("active") boolean active,
            @PathVariable("page") @PositiveOrZero int page,
            @PathVariable("size") @Positive @Max(100) int size) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active, page, size));
    }

    @GetMapping("/current/navigation")
    public ResponseEntity<ApplicationNavigationResponse> getNavigation(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(adapter.getNavigation(jwt));
    }

    @GetMapping("/{code}")
    public ResponseEntity<ApplicationResponse> getById(@PathVariable("code") String code) throws Exception {
        return ResponseEntity.ok(adapter.getById(code));
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<String>> create(
            @Validated(ApplicationRequest.Create.class) @RequestBody ApplicationRequest request) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(adapter.create(request));
    }

    @PutMapping("/{code}")
    public ResponseEntity<SuccessResponse<String>> update(
            @PathVariable("code") String code,
            @Valid @RequestBody ApplicationRequest request) throws Exception {
        return ResponseEntity.ok(adapter.update(code, request));
    }
}
