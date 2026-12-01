package cl.zelie.tarea4.controller;

import cl.zelie.tarea4.dto.MotivoEliminacionDTO;
import cl.zelie.tarea4.service.RegistroService;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class RegistroAdminController {

    private final RegistroService servicio;

    public RegistroAdminController(RegistroService servicio) {
        this.servicio = servicio;
    }

    @GetMapping({"/admin-registros", "/admin-registros/"})
    public String galeria(Model modelo) {
        modelo.addAttribute("registros", servicio.listarVigentes());
        return "admin-registros";
    }

    @PostMapping("/admin-registros/{id}/eliminar")
    @ResponseBody
    public ResponseEntity<Map<String, String>> eliminar(
            @PathVariable Integer id,
            @RequestBody MotivoEliminacionDTO datos) {

        servicio.eliminar(id, datos.motivo());
        return ResponseEntity.ok(Map.of("mensaje", "Registro eliminado"));
    }
}