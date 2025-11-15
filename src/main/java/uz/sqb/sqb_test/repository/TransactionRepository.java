package uz.sqb.sqb_test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import uz.sqb.sqb_test.entity.Transaction;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t FROM Transaction t WHERE t.clientId = :id and t.serviceId = :serviceId and t.createdAt BETWEEN :dateFrom AND :dateTo")
    List<Transaction> findAllByServiceIdAndFromDateAndToDate(Long serviceId, Long id, LocalDateTime dateFrom, LocalDateTime dateTo);
}
