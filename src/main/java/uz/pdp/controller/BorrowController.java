package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import uz.pdp.model.dto.BookDto;
import uz.pdp.service.BookService;

import java.util.List;


@Controller
@RequestMapping("/borrow")
public class BorrowController {

    private final BookService bookService;

    public BorrowController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/add")
    public String createPage(Model model) {
        List<BookDto> books = bookService.getAll();
        model.addAttribute("books", books);
        return "borrow-add";
    }

}
