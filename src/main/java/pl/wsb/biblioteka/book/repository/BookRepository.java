package pl.wsb.biblioteka.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pl.wsb.biblioteka.book.entity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("""
            SELECT b.category AS category,
                   COUNT(b) AS bookCount
            FROM Book b
            GROUP BY b.category
            ORDER BY b.category
            """)
    List<BookCategoryCount> countBooksByCategory();

}