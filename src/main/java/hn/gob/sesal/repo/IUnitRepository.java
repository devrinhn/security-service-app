package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.Unit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUnitRepository extends JpaRepository<Unit, Integer> {

    List<Unit> findByActive(boolean active);

    Page<Unit> findByActive(boolean active, Pageable pageable);
}
