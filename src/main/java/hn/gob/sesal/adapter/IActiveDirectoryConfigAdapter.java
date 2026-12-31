package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.ActiveDirectoryConfigRequest;
import hn.gob.sesal.response.ActiveDirectoryConfigResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IActiveDirectoryConfigAdapter {

    ActiveDirectoryConfigResponse getById(Integer id) throws Exception;

    List<ActiveDirectoryConfigResponse> getByActive(boolean active) throws Exception;

    PageResponse<ActiveDirectoryConfigResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<Integer> create(ActiveDirectoryConfigRequest request) throws Exception;

    SuccessResponse<Integer> update(Integer id, ActiveDirectoryConfigRequest request) throws Exception;
}
