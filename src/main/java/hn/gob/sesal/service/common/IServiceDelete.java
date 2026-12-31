package hn.gob.sesal.service.common;

public interface IServiceDelete<ID> {

    int delete(ID id) throws Exception;
}
