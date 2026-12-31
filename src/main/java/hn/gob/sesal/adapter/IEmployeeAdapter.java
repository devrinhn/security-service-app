package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.EmployeeRequest;
import hn.gob.sesal.response.EmployeeResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IEmployeeAdapter {

    EmployeeResponse getById(Integer id) throws Exception;

    List<EmployeeResponse> getByActive(boolean active) throws Exception;

    PageResponse<EmployeeResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<Integer> create(EmployeeRequest request) throws Exception;

    SuccessResponse<Integer> update(Integer id, EmployeeRequest request) throws Exception;
}
