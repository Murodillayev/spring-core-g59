package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.model.Book;
import uz.pdp.model.dto.BookDto;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookMapper {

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
}
