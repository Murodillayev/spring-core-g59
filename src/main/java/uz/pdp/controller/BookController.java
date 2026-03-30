package uz.pdp.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.model.Book;
import uz.pdp.model.dto.AuthorDto;
import uz.pdp.model.dto.BookCreateDto;
import uz.pdp.model.dto.BookDto;
import uz.pdp.model.dto.BorrowCreateDto;
import uz.pdp.service.AuthorService;
import uz.pdp.service.BookService;

import java.util.List;

@Controller
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;
    private final AuthorService authorService;

    //    @RequestMapping(method = RequestMethod.GET)
    @GetMapping
    public String list(Model model) {
        List<BookDto> books = service.getAll();
        model.addAttribute("books", books);


        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
        UserDetails sessionUser = (UserDetails) authentication.getPrincipal();
        System.out.println("sessionUser: " + sessionUser.toString());
        System.out.println("username: " + sessionUser.getUsername());
        System.out.println("role: " + sessionUser.getAuthorities());

        System.out.println();
        return "books";
    }

    // GET http:localhost:8080/book

    @GetMapping("/add")
    public String createPage(Model model) {
        List<AuthorDto> authors = authorService.getAll();
        model.addAttribute("authors", authors);
        return "book-add";
    }

    // GET http:localhost:8080/book/add

    @PostMapping("/add")
    public String create(@ModelAttribute BookCreateDto dto) {
        service.create(dto);
        return "books";
    }
    // IP

    // POST http:localhost:8080/book/add  body{name,imgUrl,...} header{username,parol}


}
