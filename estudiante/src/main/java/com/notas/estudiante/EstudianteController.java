package com.notas.estudiante;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("lista", service.listar());
        return "index";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Estudiante estudiante) {
        service.guardar(estudiante);
        return "redirect:/";
    }
}
