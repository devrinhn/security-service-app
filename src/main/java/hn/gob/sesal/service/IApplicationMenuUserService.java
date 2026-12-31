package hn.gob.sesal.service;

import java.util.List;

import hn.gob.sesal.model.ApplicationMenuUser;
import hn.gob.sesal.model.ApplicationMenuUserId;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IApplicationMenuUserService extends IServiceCrud<ApplicationMenuUser, ApplicationMenuUserId> {

    List<ApplicationMenuUser> getAuthorized(String userName, String applicationCode);

    boolean existsById(ApplicationMenuUserId id);
}
