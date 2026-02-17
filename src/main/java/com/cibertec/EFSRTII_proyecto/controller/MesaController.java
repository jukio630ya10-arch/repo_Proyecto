package com.cibertec.EFSRTII_proyecto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.EFSRTII_proyecto.model.EstadoRegistro;
import com.cibertec.EFSRTII_proyecto.model.Mesa;
import com.cibertec.EFSRTII_proyecto.service.MesaService;

@Controller
@RequestMapping("/mesas")
public class MesaController {
    private final MesaService service;

    public MesaController(MesaService service) { this.service = service; }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("mesas", service.listar());
        model.addAttribute("mesa", new Mesa());
        model.addAttribute("estados", EstadoRegistro.values());
        return "mesa/lista";
    }

    @PostMapping
    public String guardar(Mesa mesa) {
        service.guardar(mesa);
        return "redirect:/mesas";
    }
}
