package uz.pdp.model.dto;

import lombok.*;
import uz.pdp.model.Author;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookDto {
    private String id;
    private String name;
    private String imgUrl;
    private String author;
    private String description;
    private Integer page;
    private Integer publishYear;
}
