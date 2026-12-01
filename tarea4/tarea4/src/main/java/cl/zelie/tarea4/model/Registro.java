package cl.zelie.tarea4.model;

import jakarta.persistence.*;

import java.util.Locale;
import java.util.Set;

@Entity
@Table(name = "registro")
public class Registro {

    private static final Set<String> EXTENSIONES_VIDEO = Set.of("mp4", "webm");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ruta_archivo", nullable = false, length = 300)
    private String rutaArchivo;

    @Column(name = "nombre_archivo", nullable = false, length = 300)
    private String nombreArchivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "avistamiento_id", nullable = false)
    private Avistamiento avistamiento;

    @Column(name = "eliminado", nullable = false)
    private boolean eliminado;

    public Registro() {}

    public Integer getId() { return id; }
    public String getRutaArchivo() { return rutaArchivo; }
    public String getNombreArchivo() { return nombreArchivo; }
    public Avistamiento getAvistamiento() { return avistamiento; }
    public boolean isEliminado() { return eliminado; }
    public void setEliminado(boolean eliminado) { this.eliminado = eliminado; }

    private String extension() {
        int punto = rutaArchivo.lastIndexOf('.');
        return punto < 0 ? "" : rutaArchivo.substring(punto + 1).toLowerCase(Locale.ROOT);
    }

    public boolean isVideo() {
        return EXTENSIONES_VIDEO.contains(extension());
    }

    public String getMimetype() {
        return switch (extension()) {
            case "jpg", "jpeg" -> "image/jpeg";
            case "png" -> "image/png";
            case "gif" -> "image/gif";
            case "webp" -> "image/webp";
            case "mp4" -> "video/mp4";
            case "webm" -> "video/webm";
            default -> "application/octet-stream";
        };
    }
}