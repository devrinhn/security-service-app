package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEmployeeRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByActive(boolean active);

    Page<Employee> findByActive(boolean active, Pageable pageable);
}
