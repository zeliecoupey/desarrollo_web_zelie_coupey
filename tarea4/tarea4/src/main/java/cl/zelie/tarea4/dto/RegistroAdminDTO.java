package cl.zelie.tarea4.dto;

public record RegistroAdminDTO(
    Integer id,
    boolean video,
    String mimetype,
    String nombreArchivo,
    String fechaHora,
    String comuna,
    String email
) {}