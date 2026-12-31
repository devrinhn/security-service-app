package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.Institution;
import hn.gob.sesal.repo.IInstitutionRepository;
import hn.gob.sesal.service.IInstitutionService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class InstitutionService
        extends ServiceCrudImpl<Institution, Integer>
        implements IInstitutionService {

    @Autowired
    private IInstitutionRepository repo;

    @Override
    public JpaRepository<Institution, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<Institution> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<Institution> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(Integer id) {
        return repo.existsById(id);
    }

    @Override
    public Institution setBase(Institution base, Institution changes) {
        base.setName(changes.getName());
        base.setInitials(changes.getInitials());
        base.setDescription(changes.getDescription());
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public Institution setBase(Institution base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
