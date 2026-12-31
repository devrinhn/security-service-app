package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.FundingSource;
import hn.gob.sesal.repo.IFundingSourceRepository;
import hn.gob.sesal.service.IFundingSourceService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class FundingSourceService
        extends ServiceCrudImpl<FundingSource, Integer>
        implements IFundingSourceService {

    @Autowired
    private IFundingSourceRepository repo;

    @Override
    public JpaRepository<FundingSource, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<FundingSource> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<FundingSource> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(Integer id) {
        return repo.existsById(id);
    }

    @Override
    public FundingSource setBase(FundingSource base, FundingSource changes) {
        base.setName(changes.getName());
        base.setInitials(changes.getInitials());
        base.setDescription(changes.getDescription());
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public FundingSource setBase(FundingSource base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
