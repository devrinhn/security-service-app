package hn.gob.sesal.service;

import hn.gob.sesal.model.ApplicationMenu;
import hn.gob.sesal.model.ApplicationMenuId;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IApplicationMenuService extends IServiceCrud<ApplicationMenu, ApplicationMenuId> {

    boolean existsById(ApplicationMenuId id);
}
