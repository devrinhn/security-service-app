package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.ApplicationMenu;
import hn.gob.sesal.model.ApplicationMenuId;
import hn.gob.sesal.repo.IApplicationMenuRepository;
import hn.gob.sesal.service.IApplicationMenuService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class ApplicationMenuService
        extends ServiceCrudImpl<ApplicationMenu, ApplicationMenuId>
        implements IApplicationMenuService {

    @Autowired
    private IApplicationMenuRepository repo;

    @Override
    public JpaRepository<ApplicationMenu, ApplicationMenuId> getRepo() {
        return repo;
    }

    @Override
    public List<ApplicationMenu> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<ApplicationMenu> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(ApplicationMenuId id) {
        return repo.existsById(id);
    }

    @Override
    public ApplicationMenu setBase(ApplicationMenu base, ApplicationMenu changes) {
        base.setPath(changes.getPath());
        base.setTitle(changes.getTitle());
        base.setIcon(changes.getIcon());
        base.setCssClass(changes.getCssClass());
        base.setExtraLink(changes.getExtraLink());
        base.setLabel(changes.getLabel());
        base.setLabelClass(changes.getLabelClass());
        base.setParentId(changes.getParentId());
        base.setParentApplicationCode(changes.getParentApplicationCode());
        base.setParent(changes.getParent());
        if (changes.getActive() != null) {
            base.setActive(changes.getActive());
        }
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public ApplicationMenu setBase(ApplicationMenu base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
