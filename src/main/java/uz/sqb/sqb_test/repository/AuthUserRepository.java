package uz.sqb.sqb_test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.sqb.sqb_test.entity.AuthUser;

import java.util.Optional;

public interface AuthUserRepository extends JpaRepository<AuthUser, Long> {
    Optional<AuthUser> findByPhoneNumber(String fromUser);
    Optional<AuthUser> findByWalletNumber(String fromUser);
}
