package pl.wsb.biblioteka.book.dto;

import pl.wsb.biblioteka.book.repository.BookCategoryCount;

public record BookCategoryCountDTO(
        String category,
        long bookCount
) {
    public static BookCategoryCountDTO from(
            BookCategoryCount result) {

        return new BookCategoryCountDTO(
                result.getCategory().name(),
                result.getBookCount()
        );
    }
}