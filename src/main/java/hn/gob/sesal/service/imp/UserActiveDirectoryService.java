package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.UserActiveDirectory;
import hn.gob.sesal.repo.IUserActiveDirectoryRepository;
import hn.gob.sesal.service.IUserActiveDirectoryService;
import hn.gob.sesal.service.common.IServiceBaseImp;

@Service
public class UserActiveDirectoryService
        extends IServiceBaseImp<UserActiveDirectory, String>
        implements IUserActiveDirectoryService {

    @Autowired
    private IUserActiveDirectoryRepository repo;

    @Override
    public JpaRepository<UserActiveDirectory, String> getRepo() {
        return repo;
    }

    @Override
    public List<UserActiveDirectory> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<UserActiveDirectory> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(String id) {
        return repo.existsById(id);
    }
}
