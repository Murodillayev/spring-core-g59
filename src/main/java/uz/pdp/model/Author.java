package uz.pdp.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.model.base.IdEntity;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Author extends IdEntity {
    private String fullName;
}
