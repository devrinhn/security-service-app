package hn.gob.sesal.service;

import hn.gob.sesal.model.Unit;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IUnitService extends IServiceCrud<Unit, Integer> {

    boolean existsById(Integer id);
}
