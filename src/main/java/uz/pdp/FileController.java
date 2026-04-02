package uz.pdp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Controller
public class FileController {


    @GetMapping("/upload")
    public String uploadPage() {
        return "file-upload";
    }


    @PostMapping("/uploads")
    public String uploadPage(@RequestParam(name = "files") MultipartFile[] fileArr) {


        for (MultipartFile file : fileArr) {
            Path path = Paths.get("/Users/macbookpro/Documents/pdp/g59-spring-core/src/main/resources/store", file.getOriginalFilename());

            try {
//            Files.write(path, file.getBytes(), StandardOpenOption.CREATE);
                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


        return "file-upload";
    }

    @PostMapping("/upload")
    public String uploadPage(@RequestParam(name = "file") MultipartFile file) {
        System.out.println(file.getOriginalFilename());

        Path path = Paths.get("/Users/macbookpro/Documents/pdp/g59-spring-core/src/main/resources/store", file.getOriginalFilename());


        try {
//            Files.write(path, file.getBytes(), StandardOpenOption.CREATE);
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "file-upload";
    }

    @PostMapping("/upload-in-dto")
    public String uploadPage(@ModelAttribute UserRegisterDto dto) {


        Path path = Paths.get("/Users/macbookpro/Documents/pdp/g59-spring-core/src/main/resources/store", dto.getImg().getOriginalFilename());


        try {
//            Files.write(path, file.getBytes(), StandardOpenOption.CREATE);
            Files.copy(dto.getImg().getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // save user data

        return "file-upload";
    }

    @PostMapping("/param")
    public String testParam(@RequestParam(name = "param") String name) {
        System.out.println(name);
        return "file-upload";
    }

    @GetMapping("/path/{id}")
    public String testPathVar(@PathVariable(name = "id") String id, @RequestParam(name = "param") String name) {
        System.out.println(id);
        return "file-upload";
    }

    @GetMapping("/img")
    public String imagePage(Model model) {
        String img = "http://localhost:9090/file/Screenshot 2026-03-26 at 18.06.45.png";

        model.addAttribute("img", img);
        return "test";
    }


}
