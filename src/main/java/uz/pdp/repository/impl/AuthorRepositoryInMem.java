package uz.pdp.repository.impl;

import org.springframework.stereotype.Component;
import uz.pdp.model.Author;
import uz.pdp.repository.AuthorRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Component
public class AuthorRepositoryInMem implements AuthorRepository {

    private final List<Author> AUTHORS = new CopyOnWriteArrayList<>();


    @Override
    public List<Author> findAll() {

        return AUTHORS.stream().filter(author -> author.getDeleted() == false).collect(Collectors.toList());
    }

    @Override
    public Optional<Author> findById(String id) {
        return AUTHORS.stream().filter(a -> a.getId().equals(id) && a.getDeleted() == false).findFirst();
    }

    @Override
    public Author save(Author author) {
        Optional<Author> byId = findById(author.getId());
        if (byId.isPresent()) {
            AUTHORS.remove(byId.get());
        }
        AUTHORS.add(author);
        return author;
    }

    @Override
    public void delete(Author author) {
        author.setDeleted(true);
        save(author);
    }
}
