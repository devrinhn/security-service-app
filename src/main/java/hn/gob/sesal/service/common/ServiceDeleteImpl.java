package hn.gob.sesal.service.common;

import org.springframework.data.jpa.repository.JpaRepository;

public abstract class ServiceDeleteImpl<T, ID> implements IServiceDelete<ID> {

    public abstract JpaRepository<T, ID> getRepo();

    @Override
    public int delete(ID id) throws Exception {
        try {
            getRepo().deleteById(id);
            return 200;
        } catch (Exception e) {
            throw e;
        }
    }
}
