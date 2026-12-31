package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.model.ApplicationMenuUserId;
import hn.gob.sesal.request.ApplicationMenuUserRequest;
import hn.gob.sesal.request.ApplicationMenuUserUpdateRequest;
import hn.gob.sesal.response.ApplicationMenuUserResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IApplicationMenuUserAdapter {

    ApplicationMenuUserResponse getById(ApplicationMenuUserId id) throws Exception;

    List<ApplicationMenuUserResponse> getByActive(boolean active) throws Exception;

    PageResponse<ApplicationMenuUserResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<ApplicationMenuUserId> update(ApplicationMenuUserId id, ApplicationMenuUserUpdateRequest request) throws Exception;

    SuccessResponse<ApplicationMenuUserId> create(ApplicationMenuUserRequest request) throws Exception;
}
