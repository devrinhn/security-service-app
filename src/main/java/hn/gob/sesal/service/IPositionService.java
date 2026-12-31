package hn.gob.sesal.service;

import hn.gob.sesal.model.Position;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IPositionService extends IServiceCrud<Position, Integer> {

    boolean existsById(Integer id);
}
