package uz.pdp.repository;

import uz.pdp.model.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository {
    List<Author> findAll();

    Optional<Author> findById(String id);

    Author save(Author author);

    void delete(Author author);

}
