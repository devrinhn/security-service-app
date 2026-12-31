package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.ApplicationMenu;
import hn.gob.sesal.model.ApplicationMenuId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IApplicationMenuRepository extends JpaRepository<ApplicationMenu, ApplicationMenuId> {

    List<ApplicationMenu> findByActive(boolean active);

    Page<ApplicationMenu> findByActive(boolean active, Pageable pageable);
}
