package pl.wsb.biblioteka.loan.dto;

import pl.wsb.biblioteka.loan.entity.Loan;

import java.time.LocalDate;

public record LoanSearchDTO(
        Long id,
        Long readerId,
        String status,
        LocalDate dueDate
) {
    public static LoanSearchDTO from(Loan loan) {
        return new LoanSearchDTO(
                loan.getId(),
                loan.getReader().getId(),
                loan.getStatus().name(),
                loan.getDueDate()
        );
    }
}