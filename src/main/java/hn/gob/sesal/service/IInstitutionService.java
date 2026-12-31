package hn.gob.sesal.service;

import hn.gob.sesal.model.Institution;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IInstitutionService extends IServiceCrud<Institution, Integer> {

    boolean existsById(Integer id);
}
