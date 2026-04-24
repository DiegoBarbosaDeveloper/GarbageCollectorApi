package co.edu.ustavillavo.garbage_collector.repository;

import co.edu.ustavillavo.garbage_collector.entity.RecyclingPlant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecyclingPlantRepository extends JpaRepository<RecyclingPlant, Long> {

    boolean existsByName(String name);
}