package hn.gob.sesal.service.common;

public interface IServiceCrud<T, ID> extends IServiceBase<T, ID> {

    int update(T t, ID id) throws Exception;

    int update(ID id, boolean active, String usuario) throws Exception;
}
