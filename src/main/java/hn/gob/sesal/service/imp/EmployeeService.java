package hn.gob.sesal.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import hn.gob.sesal.model.Employee;
import hn.gob.sesal.repo.IEmployeeRepository;
import hn.gob.sesal.service.IEmployeeService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class EmployeeService
        extends ServiceCrudImpl<Employee, Integer>
        implements IEmployeeService {

    @Autowired
    private IEmployeeRepository repo;

    @Override
    public JpaRepository<Employee, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<Employee> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<Employee> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(Integer id) {
        return repo.existsById(id);
    }

    @Override
    public Employee setBase(Employee base, Employee changes) {
        base.setDni(changes.getDni());
        base.setName(changes.getName());
        base.setPersonalEmail(changes.getPersonalEmail());
        base.setMobilePhone(changes.getMobilePhone());
        base.setDepartmentOffice(changes.getDepartmentOffice());
        base.setPosition(changes.getPosition());
        base.setFundingSource(changes.getFundingSource());
        base.setMunicipality(changes.getMunicipality());
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public Employee setBase(Employee base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
