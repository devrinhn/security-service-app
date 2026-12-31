package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.Position;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPositionRepository extends JpaRepository<Position, Integer> {

    List<Position> findByActive(boolean active);

    Page<Position> findByActive(boolean active, Pageable pageable);
}
