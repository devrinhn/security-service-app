package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.UnitRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.response.UnitResponse;

public interface IUnitAdapter {

    UnitResponse getById(Integer id) throws Exception;

    List<UnitResponse> getByActive(boolean active) throws Exception;

    PageResponse<UnitResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<Integer> create(UnitRequest request) throws Exception;

    SuccessResponse<Integer> update(Integer id, UnitRequest request) throws Exception;
}
