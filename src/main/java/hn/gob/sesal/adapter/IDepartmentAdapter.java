package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.response.DepartmentResponse;
import hn.gob.sesal.response.PageResponse;

public interface IDepartmentAdapter {

    DepartmentResponse getById(String id) throws Exception;

    List<DepartmentResponse> getByActive(boolean active) throws Exception;

    PageResponse<DepartmentResponse> getByActive(boolean active, int page, int size) throws Exception;
}
