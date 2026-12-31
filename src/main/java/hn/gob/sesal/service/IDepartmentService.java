package hn.gob.sesal.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import hn.gob.sesal.model.Department;

public interface IDepartmentService {

    Department getById(String id);

    List<Department> getByActive(boolean active);

    Page<Department> getByActive(boolean active, Pageable pageable);
}
