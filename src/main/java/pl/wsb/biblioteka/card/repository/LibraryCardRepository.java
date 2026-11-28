package pl.wsb.biblioteka.card.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.biblioteka.card.entity.LibraryCard;

public interface LibraryCardRepository
        extends JpaRepository<LibraryCard, Long> {

}