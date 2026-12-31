package hn.gob.sesal.service.common;

public abstract class ServiceCrudImpl<T, ID>
        extends IServiceBaseImp<T, ID> implements IServiceCrud<T, ID> {

    public abstract T setBase(T base, T o);

    public abstract T setBase(T base, boolean active, String usuario);

    @Override
    public int update(T t, ID id) throws Exception {
        try {
            T base = getById(id);
            if (base == null) {
                return 204;
            }

            base = setBase(base, t);
            getRepo().save(base);
            return 200;
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public int update(ID id, boolean active, String usuario) throws Exception {
        try {
            T base = getById(id);
            if (base == null) {
                return 204;
            }

            base = setBase(base, active, usuario);
            getRepo().save(base);
            return 200;
        } catch (Exception e) {
            throw e;
        }
    }
}
