package hn.gob.sesal.service;

import hn.gob.sesal.model.DepartmentOffice;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IDepartmentOfficeService extends IServiceCrud<DepartmentOffice, Integer> {

    boolean existsById(Integer id);
}
