package uz.pdp.validator;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import uz.pdp.model.Author;
import uz.pdp.repository.AuthorRepository;

@Component
public class AuthorValidator {
    private final AuthorRepository repository;

    public AuthorValidator(@Qualifier("authorRepositoryImplWithNamedJdbc") AuthorRepository repository) {
        this.repository = repository;
    }

    public Author existAndGet(String id) {
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Author Not Found!")
        );
    }
}
