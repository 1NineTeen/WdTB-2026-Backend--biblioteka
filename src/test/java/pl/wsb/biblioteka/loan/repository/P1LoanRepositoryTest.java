package pl.wsb.biblioteka.loan.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.biblioteka.loan.entity.Loan;
import pl.wsb.biblioteka.loan.entity.LoanStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1LoanRepositoryTest {

    @Autowired
    private LoanRepository loanRepository;

    @Test
    @DisplayName("P1 Wypozyczenia czytelnika o podanym adresie email")
    void findLoansByReaderEmail() {

        List<Loan> found =
                loanRepository.findByReader_EmailOrderByLoanDateDesc(
                        "jan@example.com");

        assertThat(found).hasSize(1);

        assertThat(found.get(0).getReader().getEmail())
                .isEqualTo("jan@example.com");

        assertThat(found.get(0).getStatus())
                .isEqualTo(LoanStatus.RETURNED);

        assertThat(
                loanRepository.findByReader_EmailOrderByLoanDateDesc(
                        "nieistniejacy@example.com")
        ).isEmpty();
    }
}