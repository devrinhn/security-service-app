package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.UserActiveDirectoryRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.response.UserActiveDirectoryResponse;

public interface IUserActiveDirectoryAdapter {

    UserActiveDirectoryResponse getById(String id) throws Exception;

    List<UserActiveDirectoryResponse> getByActive(boolean active) throws Exception;

    PageResponse<UserActiveDirectoryResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<String> create(UserActiveDirectoryRequest request) throws Exception;
}
