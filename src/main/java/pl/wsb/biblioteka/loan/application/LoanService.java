package pl.wsb.biblioteka.loan.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pl.wsb.biblioteka.loan.repository.LoanRepository;
import pl.wsb.biblioteka.book.repository.BookRepository;
import pl.wsb.biblioteka.reader.repository.ReaderRepository;
import pl.wsb.biblioteka.loan.entity.Loan;
import pl.wsb.biblioteka.loan.entity.LoanStatus;
import pl.wsb.biblioteka.loan.dto.*;
import pl.wsb.biblioteka.reader.entity.Reader;
import pl.wsb.biblioteka.book.entity.Book;
import pl.wsb.biblioteka.common.exception.*;

import java.time.LocalDate;
import java.util.List;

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

    public List<LoanResponseDTO> all() {
        return loans.findAll().stream()
                .map(LoanResponseDTO::from)
                .toList();
    }

    public List<LoanSearchDTO> search(LoanStatus status) {
        return loans.findByStatus(status).stream()
                .map(LoanSearchDTO::from)
                .toList();
    }

    @Transactional
    public LoanResponseDTO create(NewLoanRequestDTO request) {

        Reader reader = readers.findById(request.readerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nie znaleziono czytelnika"));

        if (!Boolean.TRUE.equals(reader.getActive())) {
            throw new LoanConflictException(
                    "Czytelnik nie jest aktywny");
        }

        List<Book> selectedBooks =
                books.findAllById(request.bookIds());

        if (selectedBooks.size() != request.bookIds().size()) {
            throw new ResourceNotFoundException(
                    "Nie znaleziono wszystkich ksiazek");
        }

        for (Book book : selectedBooks) {
            if (!Boolean.TRUE.equals(book.getAvailable())) {
                throw new LoanConflictException(
                        "Ksiazka jest niedostepna: "
                                + book.getTitle());
            }
        }

        Loan loan = new Loan(
                LocalDate.now(),
                request.dueDate(),
                null,
                LoanStatus.ACTIVE,
                0,
                reader
        );

        loan.getBooks().addAll(selectedBooks);

        for (Book book : selectedBooks) {
            book.setAvailable(false);
        }

        return LoanResponseDTO.from(loans.save(loan));
    }
    private Loan find(Long id) {
        return loans.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nie znaleziono wypozyczenia: " + id));
    }

    public LoanDetailsDTO byId(Long id) {
        return LoanDetailsDTO.from(find(id));
    }

    @Transactional
    public LoanResponseDTO returnLoan(Long id) {

        Loan loan = find(id);

        if (loan.getStatus() == LoanStatus.RETURNED) {
            throw new LoanConflictException(
                    "Wypozyczenie zostalo juz zwrocone");
        }

        loan.markReturned(LocalDate.now());

        for (Book book : loan.getBooks()) {
            book.setAvailable(true);
        }

        return LoanResponseDTO.from(loans.save(loan));
    }
}