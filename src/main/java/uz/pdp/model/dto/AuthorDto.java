package uz.pdp.model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class AuthorDto {
    private String id;
    private String fullName;
}
