package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.ApplicationMenuUser;
import hn.gob.sesal.model.ApplicationMenuUserId;
import hn.gob.sesal.repo.IApplicationMenuUserRepository;
import hn.gob.sesal.service.IApplicationMenuUserService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class ApplicationMenuUserService
        extends ServiceCrudImpl<ApplicationMenuUser, ApplicationMenuUserId>
        implements IApplicationMenuUserService {

    @Autowired
    private IApplicationMenuUserRepository repo;

    @Override
    public JpaRepository<ApplicationMenuUser, ApplicationMenuUserId> getRepo() {
        return repo;
    }

    @Override
    public List<ApplicationMenuUser> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<ApplicationMenuUser> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public List<ApplicationMenuUser> getAuthorized(String userName, String applicationCode) {
        return repo.findAuthorized(userName, applicationCode);
    }

    @Override
    public ApplicationMenuUser setBase(ApplicationMenuUser base, ApplicationMenuUser changes) {
        return setBase(base, changes.getActive(), changes.getUpdatedBy());
    }

    @Override
    public ApplicationMenuUser setBase(ApplicationMenuUser base, boolean active, String userName) {
        base.setActive(active);
        base.setUpdatedBy(userName);
        return base;
    }

    @Override
    public boolean existsById(ApplicationMenuUserId id) {
        return repo.existsById(id);
    }
}
