package cl.zelie.tarea4.controller;

import cl.zelie.tarea4.dto.EstadisticasRegistrosDTO;
import cl.zelie.tarea4.service.RegistroService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class EstadisticasRegistrosController {

    private final RegistroService servicio;

    public EstadisticasRegistrosController(RegistroService servicio) {
        this.servicio = servicio;
    }

    @GetMapping({"/estadisticas-registros", "/estadisticas-registros/"})
    public String pagina() {
        return "estadisticas-registros";
    }

    @GetMapping("/api/registros/estadisticas")
    @ResponseBody
    public EstadisticasRegistrosDTO datos() {
        return servicio.estadisticas();
    }
}