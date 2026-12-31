package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends JpaRepository<User, String> {

    List<User> findByActive(boolean active);

    Page<User> findByActive(boolean active, Pageable pageable);
}
