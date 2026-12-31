package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.Application;
import hn.gob.sesal.repo.IApplicationRepository;
import hn.gob.sesal.service.IApplicationService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class ApplicationService
        extends ServiceCrudImpl<Application, String>
        implements IApplicationService {

    @Autowired
    private IApplicationRepository repo;

    @Override
    public JpaRepository<Application, String> getRepo() {
        return repo;
    }

    @Override
    public List<Application> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<Application> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(String id) {
        return repo.existsById(id);
    }

    @Override
    public Application setBase(Application base, Application changes) {
        base.setApplicationNumber(changes.getApplicationNumber());
        base.setName(changes.getName());
        base.setDescription(changes.getDescription());
        base.setInitials(changes.getInitials());
        if (changes.getActive() != null) {
            base.setActive(changes.getActive());
        }
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public Application setBase(Application base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
