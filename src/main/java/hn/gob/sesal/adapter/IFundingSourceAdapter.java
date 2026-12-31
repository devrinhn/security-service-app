package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.FundingSourceRequest;
import hn.gob.sesal.response.FundingSourceResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IFundingSourceAdapter {

    FundingSourceResponse getById(Integer id) throws Exception;

    List<FundingSourceResponse> getByActive(boolean active) throws Exception;

    PageResponse<FundingSourceResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<Integer> create(FundingSourceRequest request) throws Exception;

    SuccessResponse<Integer> update(Integer id, FundingSourceRequest request) throws Exception;
}
