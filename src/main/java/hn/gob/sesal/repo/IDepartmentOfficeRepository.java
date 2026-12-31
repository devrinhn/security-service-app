package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.DepartmentOffice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDepartmentOfficeRepository extends JpaRepository<DepartmentOffice, Integer> {

    List<DepartmentOffice> findByActive(boolean active);

    Page<DepartmentOffice> findByActive(boolean active, Pageable pageable);
}
