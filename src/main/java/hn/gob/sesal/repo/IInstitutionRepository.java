package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.Institution;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IInstitutionRepository extends JpaRepository<Institution, Integer> {

    List<Institution> findByActive(boolean active);

    Page<Institution> findByActive(boolean active, Pageable pageable);
}
