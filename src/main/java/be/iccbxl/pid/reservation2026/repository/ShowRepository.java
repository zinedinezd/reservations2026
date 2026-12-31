package be.iccbxl.pid.reservation2026.repository;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import be.iccbxl.pid.reservation2026.model.Location;
import be.iccbxl.pid.reservation2026.model.Show;

public interface ShowRepository extends CrudRepository<Show, Long> {
    Show findBySlug(String slug);
    Show findByTitle(String title);
    List<Show> findByLocation(Location location);
}