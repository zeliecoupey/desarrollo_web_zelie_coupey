package cl.zelie.tarea4.repository;

import cl.zelie.tarea4.model.Log;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LogRepository extends JpaRepository<Log, Long> {

    List<Log> findAllByOrderByFechaDescIdDesc();
}