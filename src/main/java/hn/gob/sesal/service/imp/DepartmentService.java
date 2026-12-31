package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.Department;
import hn.gob.sesal.repo.IDepartmentRepository;
import hn.gob.sesal.service.IDepartmentService;

@Service
public class DepartmentService implements IDepartmentService {

    @Autowired
    private IDepartmentRepository repo;

    public JpaRepository<Department, String> getRepo() {
        return repo;
    }

    @Override
    public List<Department> getByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<Department> getByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public Department getById(String id) {
        return getRepo().findById(id).orElse(null);
    }
}
