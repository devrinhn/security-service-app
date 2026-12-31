package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.UserActiveDirectory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserActiveDirectoryRepository extends JpaRepository<UserActiveDirectory, String> {

    List<UserActiveDirectory> findByActive(boolean active);

    Page<UserActiveDirectory> findByActive(boolean active, Pageable pageable);
}
