package ni.edu.uam.pateleria.repository;

import ni.edu.uam.pateleria.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByCorreo(String correo);
}
