package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.Municipality;
import hn.gob.sesal.model.MunicipalityId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMunicipalityRepository extends JpaRepository<Municipality, MunicipalityId> {

    List<Municipality> findByActive(boolean active);

    Page<Municipality> findByActive(boolean active, Pageable pageable);
}
