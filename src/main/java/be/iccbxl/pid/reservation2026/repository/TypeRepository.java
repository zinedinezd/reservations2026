package be.iccbxl.pid.reservation2026.repository;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import be.iccbxl.pid.reservation2026.model.Type;

public interface TypeRepository extends CrudRepository<Type, Long> {
    Type findByType(String type);
    Optional<Type> findById(Long id);
}