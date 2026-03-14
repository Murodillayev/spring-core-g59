package uz.pdp.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import uz.pdp.mapper.AuthorMapper;
import uz.pdp.model.Author;
import uz.pdp.model.dto.AuthorCreateDto;
import uz.pdp.model.dto.AuthorDto;
import uz.pdp.model.dto.AuthorUpdateDto;
import uz.pdp.repository.AuthorRepository;
import uz.pdp.validator.AuthorValidator;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorMapper mapper;
    private final AuthorRepository repository;
    private final AuthorValidator validator;

    public AuthorService(AuthorMapper mapper, @Qualifier("authorRepositoryImplWithNamedJdbc") AuthorRepository repository, AuthorValidator validator) {
        this.mapper = mapper;
        this.repository = repository;
        this.validator = validator;
    }

    public List<AuthorDto> getAll() {
        List<Author> authors = repository.findAll();
        return mapper.toDto(authors);
    }

    public AuthorDto get(String id) {
        Author author = validator.existAndGet(id);
        return mapper.toDto(author);
    }

    public AuthorDto create(AuthorCreateDto dto) {
        Author author = mapper.fromDto(dto);
        return mapper.toDto(repository.save(author));
    }

    public AuthorDto update(String id, AuthorUpdateDto dto) {
        Author author = validator.existAndGet(id);
        mapper.fromDto(author, dto);
        return mapper.toDto(repository.save(author));
    }

    public void delete(String id) {
        Author author = validator.existAndGet(id);
        repository.delete(author);
    }
}
