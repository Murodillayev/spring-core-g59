package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.model.Author;
import uz.pdp.model.dto.BorrowCreateDto;


@Controller
@RequestMapping("/borrow")
public class BorrowController {


    @GetMapping
    public ModelAndView createPage() {

        // bookService.getAll() -> BookDto[]

        ModelAndView modelAndView = new ModelAndView("borrow-add");
//        modelAndView.addObject("books", books);
        return modelAndView;
    }

    @PostMapping
    public String create(@ModelAttribute BorrowCreateDto dto) {
        return null;
    }
}
