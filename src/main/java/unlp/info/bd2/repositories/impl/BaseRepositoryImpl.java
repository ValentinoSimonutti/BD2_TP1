package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import unlp.info.bd2.repositories.BaseRepository;

import java.util.List;

public abstract class BaseRepositoryImpl<T, ID> implements BaseRepository<T, ID> {

    protected SessionFactory sessionFactory;
    private final Class<T> entityClass;

    // El constructor recibe la SessionFactory y la clase de la entidad
    public BaseRepositoryImpl(SessionFactory sessionFactory, Class<T> entityClass) {
        this.sessionFactory = sessionFactory;
        this.entityClass = entityClass;
    }

    @Override
    public void save(T entity) {
        // Punto 11: saveOrUpdate decide según el estado del objeto [cite: 146]
        this.sessionFactory.getCurrentSession().saveOrUpdate(entity);
    }

    @Override
    public T findById(ID id) {
        // Aquí usamos entityClass para decirle a Hibernate qué buscar
        return this.sessionFactory.getCurrentSession().get(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        // HQL dinámico usando el nombre de la clase
        return this.sessionFactory.getCurrentSession()
                .createQuery("from " + entityClass.getName(), entityClass)
                .list();
    }

    @Override
    public void delete(T entity) {
        this.sessionFactory.getCurrentSession().delete(entity);
    }

}