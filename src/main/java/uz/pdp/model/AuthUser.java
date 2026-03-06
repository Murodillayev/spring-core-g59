package uz.pdp.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.model.base.BaseEntity;
import uz.pdp.model.enums.AuthRole;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthUser extends BaseEntity {
    private String fullName;
    private String username;
    private String password;
    private String phone;
    private AuthRole role;
}
