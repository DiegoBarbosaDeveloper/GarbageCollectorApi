package co.edu.ustavillavo.garbage_collector.repository;

import co.edu.ustavillavo.garbage_collector.entity.CollectionVehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollectionVehicleRepository extends JpaRepository<CollectionVehicle, Long> {

    boolean existsByPlate(String plate);
}