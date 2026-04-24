package co.edu.ustavillavo.garbage_collector.repository;

import co.edu.ustavillavo.garbage_collector.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}