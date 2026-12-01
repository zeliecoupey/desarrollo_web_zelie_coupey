package cl.zelie.tarea4.service;

import cl.zelie.tarea4.dto.EstadisticasRegistrosDTO;
import cl.zelie.tarea4.dto.RegistroAdminDTO;
import cl.zelie.tarea4.model.Log;
import cl.zelie.tarea4.model.Registro;
import cl.zelie.tarea4.repository.LogRepository;
import cl.zelie.tarea4.repository.RegistroRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class RegistroService {

    public static final int MOTIVO_MIN = 5;
    public static final int MOTIVO_MAX = 200;

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private final RegistroRepository registros;
    private final LogRepository logs;

    public RegistroService(RegistroRepository registros, LogRepository logs) {
        this.registros = registros;
        this.logs = logs;
    }

    @Transactional(readOnly = true)
    public List<RegistroAdminDTO> listarVigentes() {
        return registros.findVigentesConDetalle().stream()
                .map(r -> new RegistroAdminDTO(
                    r.getId(),
                    r.isVideo(),
                    r.getMimetype(),
                    r.getNombreArchivo(),
                    r.getAvistamiento().getFechaHora().format(FORMATO),
                    r.getAvistamiento().getVoluntario().getComuna().getNombre(),
                    r.getAvistamiento().getVoluntario().getEmail()
                ))
                .toList();
    }

    @Transactional
    public void eliminar(Integer id, String motivoIngresado) {
        String motivo = motivoIngresado == null ? "" : motivoIngresado.trim();

        if (motivo.length() < MOTIVO_MIN || motivo.length() > MOTIVO_MAX) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El motivo debe tener entre " + MOTIVO_MIN + " y "
                    + MOTIVO_MAX + " caracteres"
            );
        }

        Registro registro = registros.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        if (registro.isEliminado()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "El registro ya estaba eliminado");
        }

        registro.setEliminado(true);
        registros.save(registro);

        logs.save(new Log(
            "eliminado registro " + id + " por usuario admin, motivo: " + motivo));
    }

    @Transactional(readOnly = true)
    public EstadisticasRegistrosDTO estadisticas() {
        return new EstadisticasRegistrosDTO(
            registros.countByEliminado(false),
            registros.countByEliminado(true)
        );
    }
}