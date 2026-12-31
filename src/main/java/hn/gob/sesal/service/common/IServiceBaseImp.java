package hn.gob.sesal.service.common;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public abstract class IServiceBaseImp<T, ID> implements IServiceBase<T, ID> {

    public abstract JpaRepository<T, ID> getRepo();

    public abstract List<T> setByActive(boolean active);

    public abstract Page<T> setByActive(boolean active, Pageable pageable);

    @Override
    public T create(T t) throws Exception {
        try {
            return getRepo().saveAndFlush(t);
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public int save(T t) throws Exception {
        try {
            getRepo().save(t);
            return 200;
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public T getById(ID id) throws Exception {
        try {
            return getRepo().findById(id).orElse(null);
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public List<T> getByActive(boolean active) throws Exception {
        try {
            return setByActive(active);
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public Page<T> getByActive(boolean active, Pageable pageable) throws Exception {
        try {
            return setByActive(active, pageable);
        } catch (Exception e) {
            throw e;
        }
    }
}
