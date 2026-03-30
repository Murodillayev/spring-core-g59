package uz.pdp.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthUserRegisterDto {
    private String fullName;
    private String username;
    private String password;
    private String phone;
}
