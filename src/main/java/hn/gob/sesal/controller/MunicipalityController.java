package hn.gob.sesal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.gob.sesal.adapter.IMunicipalityAdapter;
import hn.gob.sesal.model.MunicipalityId;
import hn.gob.sesal.response.MunicipalityResponse;
import hn.gob.sesal.response.PageResponse;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/municipalities")
public class MunicipalityController {

    @Autowired
    private IMunicipalityAdapter adapter;

    @GetMapping("/active/{active}")
    public ResponseEntity<List<MunicipalityResponse>> getByActive(
            @PathVariable("active") boolean active) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active));
    }

    @GetMapping("/page/{active}/{page}/{size}")
    public ResponseEntity<PageResponse<MunicipalityResponse>> getByActive(
            @PathVariable("active") boolean active,
            @PathVariable("page") @PositiveOrZero int page,
            @PathVariable("size") @Positive @Max(100) int size) throws Exception {
        return ResponseEntity.ok(adapter.getByActive(active, page, size));
    }

    @GetMapping("/{departmentId}/{municipalityId}")
    public ResponseEntity<MunicipalityResponse> getById(
            @PathVariable("departmentId") String departmentId,
            @PathVariable("municipalityId") String municipalityId) throws Exception {
        return ResponseEntity.ok(adapter.getById(new MunicipalityId(municipalityId, departmentId)));
    }
}
