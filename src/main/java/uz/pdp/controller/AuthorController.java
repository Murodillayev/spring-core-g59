package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.model.dto.AuthorCreateDto;
import uz.pdp.model.dto.AuthorDto;
import uz.pdp.model.dto.AuthorUpdateDto;
import uz.pdp.service.AuthorService;

import java.util.List;
// MODEL VIEW CONTROLLER
@Controller
@RequestMapping("/author")
public class AuthorController {
    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @GetMapping
    public ModelAndView authorsPage() {
        List<AuthorDto> authors = service.getAll();
        ModelAndView mav = new ModelAndView("authors");
        mav.addObject("authors", authors);
        return mav;
    }

    @GetMapping("/add")
    public String addPage() {
        return "author-add";
    }

    @GetMapping("/edit/{id}")
    public ModelAndView editPage(@PathVariable(name = "id") String id) {
        AuthorDto author = service.get(id);
        ModelAndView mav = new ModelAndView("author-edit");
        mav.addObject("author", author);
        return mav;
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable(name = "id") String id, @ModelAttribute AuthorUpdateDto dto) {
        service.update(id, dto);
        return "redirect:/author";
    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") String id) {
        service.delete(id);

        return "redirect:/author";
    }

    @PostMapping("/add")
    public String create(@ModelAttribute AuthorCreateDto dto) {
        service.create(dto);
        return "redirect:/author";
    }


}


// navbarda userni fullName mi korinishi kerak