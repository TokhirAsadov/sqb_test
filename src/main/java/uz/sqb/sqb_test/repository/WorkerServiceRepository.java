package uz.sqb.sqb_test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.sqb.sqb_test.entity.WorkerService;

public interface WorkerServiceRepository extends JpaRepository<WorkerService, Long> {
}
