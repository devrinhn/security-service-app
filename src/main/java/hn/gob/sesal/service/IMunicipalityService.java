package hn.gob.sesal.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import hn.gob.sesal.model.Municipality;
import hn.gob.sesal.model.MunicipalityId;

public interface IMunicipalityService {

    Municipality getById(MunicipalityId id);

    List<Municipality> getByActive(boolean active);

    Page<Municipality> getByActive(boolean active, Pageable pageable);

    boolean existsById(MunicipalityId id);
}
