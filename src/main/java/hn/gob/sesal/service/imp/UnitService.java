package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.Unit;
import hn.gob.sesal.repo.IUnitRepository;
import hn.gob.sesal.service.IUnitService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class UnitService
        extends ServiceCrudImpl<Unit, Integer>
        implements IUnitService {

    @Autowired
    private IUnitRepository repo;

    @Override
    public JpaRepository<Unit, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<Unit> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<Unit> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(Integer id) {
        return repo.existsById(id);
    }

    @Override
    public Unit setBase(Unit base, Unit changes) {
        base.setName(changes.getName());
        base.setInitials(changes.getInitials());
        base.setDescription(changes.getDescription());
        base.setInstitution(changes.getInstitution());
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public Unit setBase(Unit base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
