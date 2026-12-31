package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.request.UserRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;
import hn.gob.sesal.response.UserCreationResponse;
import hn.gob.sesal.response.UserResponse;

public interface IUserAdapter {

    UserResponse getById(String id) throws Exception;

    List<UserResponse> getByActive(boolean active) throws Exception;

    PageResponse<UserResponse> getByActive(boolean active, int page, int size) throws Exception;

    UserCreationResponse create(UserRequest request) throws Exception;

    SuccessResponse<String> update(String id, UserRequest request) throws Exception;
}
