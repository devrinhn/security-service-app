package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.ActiveDirectoryConfig;
import hn.gob.sesal.repo.IActiveDirectoryConfigRepository;
import hn.gob.sesal.service.IActiveDirectoryConfigService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class ActiveDirectoryConfigService
        extends ServiceCrudImpl<ActiveDirectoryConfig, Integer>
        implements IActiveDirectoryConfigService {

    @Autowired
    private IActiveDirectoryConfigRepository repo;

    @Override
    public JpaRepository<ActiveDirectoryConfig, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<ActiveDirectoryConfig> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<ActiveDirectoryConfig> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public ActiveDirectoryConfig setBase(ActiveDirectoryConfig base, ActiveDirectoryConfig changes) {
        base.setName(changes.getName());
        base.setDomain(changes.getDomain());
        base.setHost(changes.getHost());
        base.setPort(changes.getPort());
        base.setBaseDn(changes.getBaseDn());
        base.setBindDn(changes.getBindDn());
        if (changes.getBindPasswordSecret() != null && !changes.getBindPasswordSecret().isBlank()) {
            base.setBindPasswordSecret(changes.getBindPasswordSecret());
        }
        base.setUserSearchBase(changes.getUserSearchBase());
        base.setUserSearchFilter(changes.getUserSearchFilter());
        base.setUseSsl(changes.getUseSsl());
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public ActiveDirectoryConfig setBase(ActiveDirectoryConfig base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
