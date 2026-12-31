package hn.gob.sesal.service.common;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IServiceBase<T, ID> {

    T create(T t) throws Exception;

    int save(T t) throws Exception;

    T getById(ID id) throws Exception;

    List<T> getByActive(boolean active) throws Exception;

    Page<T> getByActive(boolean active, Pageable pageable) throws Exception;
}
