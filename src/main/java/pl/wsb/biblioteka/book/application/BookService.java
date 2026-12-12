package pl.wsb.biblioteka.book.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pl.wsb.biblioteka.book.dto.BookCategoryCountDTO;
import pl.wsb.biblioteka.book.repository.BookRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository books;

    public BookService(BookRepository books) {
        this.books = books;
    }

    public List<BookCategoryCountDTO> report() {
        return books.countBooksByCategory().stream()
                .map(BookCategoryCountDTO::from)
                .toList();
    }
}