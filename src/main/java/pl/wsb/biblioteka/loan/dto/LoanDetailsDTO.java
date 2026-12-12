package pl.wsb.biblioteka.loan.dto;

import pl.wsb.biblioteka.loan.entity.Loan;
import pl.wsb.biblioteka.book.entity.Book;

import java.time.LocalDate;
import java.util.List;

public record LoanDetailsDTO(
        Long id,
        String readerName,
        String readerEmail,
        LocalDate loanDate,
        LocalDate dueDate,
        LocalDate returnDate,
        String status,
        Integer renewalCount,
        List<String> bookTitles
) {
    public static LoanDetailsDTO from(Loan loan) {
        return new LoanDetailsDTO(
                loan.getId(),
                loan.getReader().getFirstName() + " "
                        + loan.getReader().getLastName(),
                loan.getReader().getEmail(),
                loan.getLoanDate(),
                loan.getDueDate(),
                loan.getReturnDate(),
                loan.getStatus().name(),
                loan.getRenewalCount(),
                loan.getBooks().stream()
                        .map(Book::getTitle).toList()
        );
    }
}