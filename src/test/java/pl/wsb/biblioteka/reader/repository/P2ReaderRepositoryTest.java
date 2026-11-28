package pl.wsb.biblioteka.reader.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.biblioteka.reader.entity.Reader;
import pl.wsb.biblioteka.loan.entity.LoanStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2ReaderRepositoryTest {

    @Autowired
    private ReaderRepository readerRepository;

    @Test
    @DisplayName("P2 Czytelnicy z wypozyczeniami o statusie OVERDUE")
    void findReadersWithOverdueLoans() {

        List<Reader> found =
                readerRepository.findReadersByLoanStatus(
                        LoanStatus.OVERDUE);

        assertThat(found).hasSize(1);

        assertThat(found.get(0).getEmail())
                .isEqualTo("piotr@example.com");

        assertThat(found.get(0).getLastName())
                .isEqualTo("Wisniewski");
    }
}