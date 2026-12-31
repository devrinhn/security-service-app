package hn.gob.sesal.service;

import hn.gob.sesal.model.UserActiveDirectory;
import hn.gob.sesal.service.common.IServiceBase;

public interface IUserActiveDirectoryService extends IServiceBase<UserActiveDirectory, String> {

    boolean existsById(String id);
}
