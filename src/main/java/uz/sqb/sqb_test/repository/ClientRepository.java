package uz.sqb.sqb_test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.sqb.sqb_test.entity.Client;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByUsernameAndPassword(String username, String password);
}
