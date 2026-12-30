package be.iccbxl.pid.reservation2026.repository;

import org.springframework.data.repository.CrudRepository;
import be.iccbxl.pid.reservation2026.model.Locality;

public interface LocalityRepository extends CrudRepository<Locality, Long> {
    Locality findByPostalCode(String postalCode);
    Locality findByLocality(String locality);
}