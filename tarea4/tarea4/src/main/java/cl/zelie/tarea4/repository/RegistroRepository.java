package cl.zelie.tarea4.repository;

import cl.zelie.tarea4.model.Registro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RegistroRepository extends JpaRepository<Registro, Integer> {

    @Query("""
        SELECT r FROM Registro r
        JOIN FETCH r.avistamiento a
        JOIN FETCH a.voluntario v
        JOIN FETCH v.comuna c
        WHERE r.eliminado = false
        ORDER BY a.fechaHora DESC, r.id DESC
        """)
    List<Registro> findVigentesConDetalle();

    long countByEliminado(boolean eliminado);
}