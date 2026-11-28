package pl.wsb.biblioteka.book.repository;

import pl.wsb.biblioteka.book.entity.BookCategory;

public interface BookCategoryCount {

    BookCategory getCategory();

    long getBookCount();

}