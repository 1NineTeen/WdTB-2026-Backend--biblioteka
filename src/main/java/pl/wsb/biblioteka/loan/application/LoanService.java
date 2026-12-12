package pl.wsb.biblioteka.loan.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.biblioteka.loan.repository.LoanRepository;
import pl.wsb.biblioteka.book.repository.BookRepository;
import pl.wsb.biblioteka.reader.repository.ReaderRepository;

@Service
@Transactional(readOnly = true)
public class LoanService {

    private final LoanRepository loans;
    private final BookRepository books;
    private final ReaderRepository readers;

    public LoanService(LoanRepository loans,
                       BookRepository books,
                       ReaderRepository readers) {
        this.loans = loans;
        this.books = books;
        this.readers = readers;
    }
}