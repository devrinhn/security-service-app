package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.InstitutionRequest;
import hn.gob.sesal.response.InstitutionResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IInstitutionAdapter {

    InstitutionResponse getById(Integer id) throws Exception;

    List<InstitutionResponse> getByActive(boolean active) throws Exception;

    PageResponse<InstitutionResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<Integer> create(InstitutionRequest request) throws Exception;

    SuccessResponse<Integer> update(Integer id, InstitutionRequest request) throws Exception;
}
