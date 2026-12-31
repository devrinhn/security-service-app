package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDepartmentRepository extends JpaRepository<Department, String> {

    List<Department> findByActive(boolean active);

    Page<Department> findByActive(boolean active, Pageable pageable);
}
