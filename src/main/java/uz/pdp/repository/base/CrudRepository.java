package uz.pdp.repository.base;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<E, I> {
    List<E> findAll();

    Optional<E> findById(I id);

    E save(E e);

    void delete(E e);
}
