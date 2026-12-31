package hn.gob.sesal.service;

import hn.gob.sesal.model.Employee;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IEmployeeService extends IServiceCrud<Employee, Integer> {

    boolean existsById(Integer id);
}
