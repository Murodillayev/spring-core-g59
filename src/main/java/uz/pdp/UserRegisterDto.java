package uz.pdp;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class UserRegisterDto {
    private String name;
    private MultipartFile img;
}
