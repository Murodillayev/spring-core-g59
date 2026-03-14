package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.model.Author;
import uz.pdp.model.Book;
import uz.pdp.model.dto.BookCreateDto;
import uz.pdp.model.dto.BookDto;
import uz.pdp.validator.AuthorValidator;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookMapper {

    private final AuthorValidator authorValidator;

    public BookMapper(AuthorValidator authorValidator) {
        this.authorValidator = authorValidator;
    }

    public BookDto toDto(Book book) {
        return BookDto.builder()
                .id(book.getId())
                .name(book.getName())
                .imgUrl(book.getImgUrl())
                .author(book.getAuthor().getFullName())
                .description(book.getDescription())
                .page(book.getPage())
                .publishYear(book.getPublishYear())
                .build();
    }

    public List<BookDto> toDto(List<Book> books) {
        return books.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Book fromDto(BookCreateDto dto) {
        Author author = authorValidator.existAndGet(dto.getAuthorId());
        Book book = new Book();
        book.setName(dto.getName());
        book.setImgUrl(dto.getImgUrl());
        book.setAuthor(author);
        book.setDescription(dto.getDescription());
        book.setPage(dto.getPage());
        book.setPublishYear(dto.getPublishYear());

        return book;
    }
}
