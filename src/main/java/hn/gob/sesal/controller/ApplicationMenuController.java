package hn.gob.sesal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import hn.gob.sesal.adapter.IApplicationMenuAdapter;
import hn.gob.sesal.model.ApplicationMenuId;
import hn.gob.sesal.request.ApplicationMenuRequest;
import hn.gob.sesal.response.ApplicationMenuResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/application-menus")
public class ApplicationMenuController {

    @Autowired
    private IApplicationMenuAdapter adapter;

    @GetMapping("/active/{active:true|false}")
    public ResponseEntity<List<ApplicationMenuResponse>> getByActive(
            @PathVariable("active") boolean active) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active));
    }

    @GetMapping("/page/{active}/{page}/{size}")
    public ResponseEntity<PageResponse<ApplicationMenuResponse>> getByActive(
            @PathVariable("active") boolean active,
            @PathVariable("page") @PositiveOrZero int page,
            @PathVariable("size") @Positive @Max(100) int size) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active, page, size));
    }

    @GetMapping("/{applicationCode}/{id}")
    public ResponseEntity<ApplicationMenuResponse> getById(
            @PathVariable("applicationCode") String applicationCode,
            @PathVariable("id") Integer id) throws Exception {
        return ResponseEntity.ok(adapter.getById(new ApplicationMenuId(id, applicationCode)));
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<ApplicationMenuId>> create(
            @Validated(ApplicationMenuRequest.Create.class) @RequestBody ApplicationMenuRequest request) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(adapter.create(request));
    }

    @PutMapping("/{applicationCode}/{id}")
    public ResponseEntity<SuccessResponse<ApplicationMenuId>> update(
            @PathVariable("applicationCode") String applicationCode,
            @PathVariable("id") Integer id,
            @Valid @RequestBody ApplicationMenuRequest request) throws Exception {
        return ResponseEntity.ok(adapter.update(new ApplicationMenuId(id, applicationCode), request));
    }
}
