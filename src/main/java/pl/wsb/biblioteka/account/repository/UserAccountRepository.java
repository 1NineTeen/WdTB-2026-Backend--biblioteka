package pl.wsb.biblioteka.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.biblioteka.account.domain.UserAccount;

public interface UserAccountRepository
        extends JpaRepository<UserAccount, Long> {

}