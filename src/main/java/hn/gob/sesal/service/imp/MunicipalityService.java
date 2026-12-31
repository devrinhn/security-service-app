package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.Municipality;
import hn.gob.sesal.model.MunicipalityId;
import hn.gob.sesal.repo.IMunicipalityRepository;
import hn.gob.sesal.service.IMunicipalityService;

@Service
public class MunicipalityService implements IMunicipalityService {

    @Autowired
    private IMunicipalityRepository repo;

    public JpaRepository<Municipality, MunicipalityId> getRepo() {
        return repo;
    }

    @Override
    public List<Municipality> getByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<Municipality> getByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public Municipality getById(MunicipalityId id) {
        return getRepo().findById(id).orElse(null);
    }

    @Override
    public boolean existsById(MunicipalityId id) {
        return repo.existsById(id);
    }
}
