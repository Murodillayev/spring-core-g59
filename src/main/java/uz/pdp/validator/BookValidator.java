package uz.pdp.validator;

import org.springframework.stereotype.Component;
import uz.pdp.model.Book;
import uz.pdp.model.dto.BookDto;
import uz.pdp.repository.BookRepository;

@Component
public class BookValidator {
    private final BookRepository repository;

    public BookValidator(BookRepository repository) {
        this.repository = repository;
    }

    public Book existAndGet(String id) {
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Book with id " + id + " does not exist")
        );

    }
}
