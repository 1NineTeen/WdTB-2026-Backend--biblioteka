package pl.wsb.biblioteka.loan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pl.wsb.biblioteka.loan.entity.Loan;
import pl.wsb.biblioteka.loan.entity.LoanStatus;

import java.util.List;

public interface LoanRepository
        extends JpaRepository<Loan, Long> {

    List<Loan> findByReader_EmailOrderByLoanDateDesc(
            String email);

    List<Loan> findByStatus(LoanStatus status);
}