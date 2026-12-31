package hn.gob.sesal.service;

import hn.gob.sesal.model.User;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IUserService extends IServiceCrud<User, String> {

    boolean existsById(String id);

    String createWithInitialPassword(User user) throws Exception;
}
