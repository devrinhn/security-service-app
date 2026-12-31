package hn.gob.sesal.service;

import hn.gob.sesal.model.Application;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IApplicationService extends IServiceCrud<Application, String> {

    boolean existsById(String id);
}
