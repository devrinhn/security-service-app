package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.PositionRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.PositionResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IPositionAdapter {

    PositionResponse getById(Integer id) throws Exception;

    List<PositionResponse> getByActive(boolean active) throws Exception;

    PageResponse<PositionResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<Integer> create(PositionRequest request) throws Exception;

    SuccessResponse<Integer> update(Integer id, PositionRequest request) throws Exception;
}
