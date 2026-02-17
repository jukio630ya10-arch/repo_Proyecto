package com.cibertec.EFSRTII_proyecto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.EFSRTII_proyecto.model.EstadoRegistro;
import com.cibertec.EFSRTII_proyecto.model.Reserva;
import com.cibertec.EFSRTII_proyecto.repository.ClienteRepository;
import com.cibertec.EFSRTII_proyecto.repository.MesaRepository;
import com.cibertec.EFSRTII_proyecto.service.ReservaService;

@Controller
@RequestMapping("/reservas")
public class ReservaController {
    private final ReservaService service;
    private final ClienteRepository clienteRepository;
    private final MesaRepository mesaRepository;

    public ReservaController(ReservaService service, ClienteRepository clienteRepository, MesaRepository mesaRepository) {
        this.service = service;
        this.clienteRepository = clienteRepository;
        this.mesaRepository = mesaRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", service.listar());
        model.addAttribute("reserva", new Reserva());
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("mesas", mesaRepository.findAll());
        model.addAttribute("estados", EstadoRegistro.values());
        return "reserva/lista";
    }

    @PostMapping
    public String guardar(Reserva reserva) {
        service.guardar(reserva);
        return "redirect:/reservas";
    }
}