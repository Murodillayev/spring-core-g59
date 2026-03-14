package uz.pdp.service;

import org.springframework.stereotype.Service;
import uz.pdp.mapper.BookMapper;
import uz.pdp.model.Book;
import uz.pdp.model.dto.BookCreateDto;
import uz.pdp.model.dto.BookDto;
import uz.pdp.repository.BookRepository;
import uz.pdp.validator.BookValidator;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;
    private final BookMapper mapper;
    private final BookValidator validator;

    public BookService(BookRepository repository, BookMapper mapper, BookValidator validator) {
        this.repository = repository;
        this.mapper = mapper;
        this.validator = validator;
    }

    public List<BookDto> getAll() {
        List<Book> books = repository.findAll();
        return mapper.toDto(books);
    }

    public BookDto get(String id) {
        Book book = validator.existAndGet(id);
        return mapper.toDto(book);
    }

    public BookDto create(BookCreateDto dto) {
        Book book = mapper.fromDto(dto);

        return mapper.toDto(repository.save(book));
    }
}
