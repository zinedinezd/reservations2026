package be.iccbxl.pid.reservation2026.repository;

import org.springframework.data.repository.CrudRepository;
import be.iccbxl.pid.reservation2026.model.Role;

public interface RoleRepository extends CrudRepository<Role, Long> {
    Role findByRole(String role);
}