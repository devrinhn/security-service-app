package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.DepartmentOfficeRequest;
import hn.gob.sesal.response.DepartmentOfficeResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IDepartmentOfficeAdapter {

    DepartmentOfficeResponse getById(Integer id) throws Exception;

    List<DepartmentOfficeResponse> getByActive(boolean active) throws Exception;

    PageResponse<DepartmentOfficeResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<Integer> create(DepartmentOfficeRequest request) throws Exception;

    SuccessResponse<Integer> update(Integer id, DepartmentOfficeRequest request) throws Exception;
}
