package co.edu.ustavillavo.garbage_collector.repository;

import co.edu.ustavillavo.garbage_collector.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<Route, Long> {
}