package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.ActiveDirectoryConfig;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IActiveDirectoryConfigRepository extends JpaRepository<ActiveDirectoryConfig, Integer> {

    List<ActiveDirectoryConfig> findByActive(boolean active);

    Page<ActiveDirectoryConfig> findByActive(boolean active, Pageable pageable);
}
