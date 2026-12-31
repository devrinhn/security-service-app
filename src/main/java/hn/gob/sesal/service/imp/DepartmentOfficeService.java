package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.DepartmentOffice;
import hn.gob.sesal.repo.IDepartmentOfficeRepository;
import hn.gob.sesal.service.IDepartmentOfficeService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class DepartmentOfficeService
        extends ServiceCrudImpl<DepartmentOffice, Integer>
        implements IDepartmentOfficeService {

    @Autowired
    private IDepartmentOfficeRepository repo;

    @Override
    public JpaRepository<DepartmentOffice, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<DepartmentOffice> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<DepartmentOffice> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(Integer id) {
        return repo.existsById(id);
    }

    @Override
    public DepartmentOffice setBase(DepartmentOffice base, DepartmentOffice changes) {
        base.setName(changes.getName());
        base.setInitials(changes.getInitials());
        base.setDescription(changes.getDescription());
        base.setUnit(changes.getUnit());
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public DepartmentOffice setBase(DepartmentOffice base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
