package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.model.ApplicationMenuId;
import hn.gob.sesal.request.ApplicationMenuRequest;
import hn.gob.sesal.response.ApplicationMenuResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IApplicationMenuAdapter {

    ApplicationMenuResponse getById(ApplicationMenuId id) throws Exception;

    List<ApplicationMenuResponse> getByActive(boolean active) throws Exception;

    PageResponse<ApplicationMenuResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<ApplicationMenuId> create(ApplicationMenuRequest request) throws Exception;

    SuccessResponse<ApplicationMenuId> update(ApplicationMenuId id, ApplicationMenuRequest request) throws Exception;
}
