package hn.gob.sesal.adapter;

import java.util.List;

import hn.gob.sesal.model.MunicipalityId;
import hn.gob.sesal.response.MunicipalityResponse;
import hn.gob.sesal.response.PageResponse;

public interface IMunicipalityAdapter {

    MunicipalityResponse getById(MunicipalityId id) throws Exception;

    List<MunicipalityResponse> getByActive(boolean active) throws Exception;

    PageResponse<MunicipalityResponse> getByActive(boolean active, int page, int size) throws Exception;
}
