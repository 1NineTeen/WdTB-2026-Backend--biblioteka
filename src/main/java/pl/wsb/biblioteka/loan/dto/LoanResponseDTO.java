package pl.wsb.biblioteka.loan.dto;

import pl.wsb.biblioteka.loan.entity.Loan;
import pl.wsb.biblioteka.book.entity.Book;

import java.time.LocalDate;
import java.util.List;

public record LoanResponseDTO(
        Long id,
        Long readerId,
        String readerName,
        LocalDate loanDate,
        LocalDate dueDate,
        LocalDate returnDate,
        String status,
        Integer renewalCount,
        List<Long> bookIds,
        List<String> bookTitles
) {
    public static LoanResponseDTO from(Loan loan) {
        return new LoanResponseDTO(
                loan.getId(),
                loan.getReader().getId(),
                loan.getReader().getFirstName() + " "
                        + loan.getReader().getLastName(),
                loan.getLoanDate(),
                loan.getDueDate(),
                loan.getReturnDate(),
                loan.getStatus().name(),
                loan.getRenewalCount(),
                loan.getBooks().stream()
                        .map(Book::getId).toList(),
                loan.getBooks().stream()
                        .map(Book::getTitle).toList()
        );
    }
}