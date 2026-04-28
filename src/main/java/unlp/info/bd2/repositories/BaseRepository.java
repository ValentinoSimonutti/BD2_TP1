package unlp.info.bd2.repositories;

import java.util.List;

/**
 * Interfaz genérica base para todos los repositorios
 * Define las operaciones CRUD estándar
 */
public interface BaseRepository<T, ID> {

    void save(T entity);

    T findById(ID id);

    List<T> findAll();

    void delete(T entity);
}