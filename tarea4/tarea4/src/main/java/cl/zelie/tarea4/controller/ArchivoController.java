package cl.zelie.tarea4.controller;

import cl.zelie.tarea4.model.Registro;
import cl.zelie.tarea4.repository.RegistroRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class ArchivoController {

    private final RegistroRepository registros;
    private final Path carpeta;

    public ArchivoController(
            RegistroRepository registros,
            @Value("${app.uploads-dir}") String carpeta) {
        this.registros = registros;
        this.carpeta = Paths.get(carpeta).toAbsolutePath().normalize();
    }

    @GetMapping("/archivos/{id}")
    public ResponseEntity<Resource> archivo(@PathVariable Integer id) {
        Registro registro = registros.findById(id)
                .filter(r -> !r.isEliminado())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Path ruta = carpeta.resolve(registro.getRutaArchivo()).normalize();

        if (!ruta.startsWith(carpeta) || !Files.isRegularFile(ruta)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(registro.getMimetype()))
                .body(new FileSystemResource(ruta));
    }
}