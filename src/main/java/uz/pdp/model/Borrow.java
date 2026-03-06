package uz.pdp.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.model.base.BaseEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Borrow extends BaseEntity {
    private String readerName;
    private String readerPhone;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private Book book;
}
