package uz.pdp.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.model.Book;
import uz.pdp.model.dto.BookDto;
import uz.pdp.model.dto.BorrowCreateDto;
import uz.pdp.service.BookService;

import java.util.List;

@Controller
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;

    //    @RequestMapping(method = RequestMethod.GET)
    @GetMapping
    public String createPage(Model model) {
        List<BookDto> books = service.getAll();
        model.addAttribute("books", books);
        return "books";
    }

    @PostMapping
    public String create(@ModelAttribute BorrowCreateDto dto) {
        return null;
    }
}
