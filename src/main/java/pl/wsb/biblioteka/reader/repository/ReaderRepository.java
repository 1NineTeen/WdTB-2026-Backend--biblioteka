package pl.wsb.biblioteka.reader.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pl.wsb.biblioteka.reader.entity.Reader;
import pl.wsb.biblioteka.loan.entity.LoanStatus;

import java.util.List;

public interface ReaderRepository extends JpaRepository<Reader, Long> {

    @Query("""
            SELECT DISTINCT r
            FROM Reader r
            JOIN r.loans l
            WHERE l.status = :status
            """)
    List<Reader> findReadersByLoanStatus(
            @Param("status") LoanStatus status);

}