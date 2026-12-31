package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.Position;
import hn.gob.sesal.repo.IPositionRepository;
import hn.gob.sesal.service.IPositionService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class PositionService
        extends ServiceCrudImpl<Position, Integer>
        implements IPositionService {

    @Autowired
    private IPositionRepository repo;

    @Override
    public JpaRepository<Position, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<Position> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<Position> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(Integer id) {
        return repo.existsById(id);
    }

    @Override
    public Position setBase(Position base, Position changes) {
        base.setName(changes.getName());
        base.setDescription(changes.getDescription());
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public Position setBase(Position base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
