package be.iccbxl.pid.reservation2026.repository;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import be.iccbxl.pid.reservation2026.model.Location;

public interface LocationRepository extends CrudRepository<Location, Long> {
    Location findByDesignation(String designation);
    Optional<Location> findById(Long id);
}