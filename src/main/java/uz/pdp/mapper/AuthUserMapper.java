package uz.pdp.mapper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import uz.pdp.model.AuthUser;
import uz.pdp.model.dto.AuthUserRegisterDto;
import uz.pdp.model.enums.AuthRole;

@Component
public class AuthUserMapper {

    private final PasswordEncoder passwordEncoder;

    public AuthUserMapper(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public AuthUser fromDto(AuthUserRegisterDto dto) {
        AuthUser authUser = new AuthUser();
        authUser.setFullName(dto.getFullName());
        authUser.setUsername(dto.getUsername());
        authUser.setPassword(passwordEncoder.encode(dto.getPassword()));
        authUser.setPhone(dto.getPhone());
        authUser.setRole(AuthRole.LIBRARIAN);
        return authUser;
    }

}
