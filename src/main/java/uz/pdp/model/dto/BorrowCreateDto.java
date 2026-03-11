package uz.pdp.model.dto;

import lombok.*;
import uz.pdp.model.Book;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BorrowCreateDto {
    private String readerName;
    private String readerPhone;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private String bookId;
}

// i18n -> internalization ->
