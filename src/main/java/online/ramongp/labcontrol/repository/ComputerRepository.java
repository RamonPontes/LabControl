package online.ramongp.labcontrol.repository;

import online.ramongp.labcontrol.model.Computer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComputerRepository extends JpaRepository<Computer, Long> {
}
