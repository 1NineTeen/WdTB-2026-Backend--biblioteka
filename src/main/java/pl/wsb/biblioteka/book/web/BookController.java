package pl.wsb.biblioteka.book.web;

import org.springframework.web.bind.annotation.*;

import pl.wsb.biblioteka.book.application.BookService;
import pl.wsb.biblioteka.book.dto.BookCategoryCountDTO;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping("/report")
    public List<BookCategoryCountDTO> report() {
        return service.report();
    }
}