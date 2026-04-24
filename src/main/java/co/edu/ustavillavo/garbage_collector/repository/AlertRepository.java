package co.edu.ustavillavo.garbage_collector.repository;

import co.edu.ustavillavo.garbage_collector.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {
}