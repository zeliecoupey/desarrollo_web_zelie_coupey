package cl.zelie.tarea4.controller;

import cl.zelie.tarea4.repository.LogRepository;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogController {

    private final LogRepository logs;

    public LogController(LogRepository logs) {
        this.logs = logs;
    }

    @GetMapping({"/mensajes-log", "/mensajes-log/"})
    @Transactional(readOnly = true)
    public String mensajes(Model modelo) {
        modelo.addAttribute("logs", logs.findAllByOrderByFechaDescIdDesc());
        return "mensajes-log";
    }
}