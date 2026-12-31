package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IApplicationRepository extends JpaRepository<Application, String> {

    List<Application> findByActive(boolean active);

    Page<Application> findByActive(boolean active, Pageable pageable);
}
