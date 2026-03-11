package uz.pdp.repository;

import uz.pdp.model.Book;
import uz.pdp.repository.base.CrudRepository;

public interface BookRepository extends CrudRepository<Book, String> {
}
