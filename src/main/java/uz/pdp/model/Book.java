package uz.pdp.model;

import lombok.*;
import uz.pdp.model.base.BaseEntity;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Book extends BaseEntity {
    private String name;


}
