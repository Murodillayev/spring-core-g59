package uz.pdp.model.dto;

import lombok.*;
import uz.pdp.model.Author;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BookCreateDto {
    private String name;
    private String imgUrl;
    private String authorId;
    private String description;
    private Integer page;
    private Integer publishYear;
}
