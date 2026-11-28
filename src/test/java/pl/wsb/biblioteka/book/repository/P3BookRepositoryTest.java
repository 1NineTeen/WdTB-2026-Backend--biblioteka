package pl.wsb.biblioteka.book.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.biblioteka.book.entity.BookCategory;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    @DisplayName("P3 Liczba ksiazek w poszczegolnych kategoriach")
    void countBooksByCategory() {

        List<BookCategoryCount> found =
                bookRepository.countBooksByCategory();

        assertThat(found)
                .extracting(
                        BookCategoryCount::getCategory,
                        BookCategoryCount::getBookCount
                )
                .containsExactlyInAnyOrder(
                        tuple(BookCategory.FANTASY, 1L),
                        tuple(BookCategory.FICTION, 1L),
                        tuple(BookCategory.SCIENCE, 1L)
                );
    }
}