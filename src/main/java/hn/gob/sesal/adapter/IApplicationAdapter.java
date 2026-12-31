package hn.gob.sesal.adapter;

import java.util.List;

import org.springframework.security.oauth2.jwt.Jwt;

import hn.gob.sesal.request.ApplicationRequest;
import hn.gob.sesal.response.ApplicationNavigationResponse;
import hn.gob.sesal.response.ApplicationResponse;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.SuccessResponse;

public interface IApplicationAdapter {

    ApplicationNavigationResponse getNavigation(Jwt jwt);

    ApplicationResponse getById(String id) throws Exception;

    List<ApplicationResponse> getByActive(boolean active) throws Exception;

    PageResponse<ApplicationResponse> getByActive(boolean active, int page, int size) throws Exception;

    SuccessResponse<String> create(ApplicationRequest request) throws Exception;

    SuccessResponse<String> update(String id, ApplicationRequest request) throws Exception;
}
