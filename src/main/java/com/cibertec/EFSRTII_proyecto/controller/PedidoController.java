package com.cibertec.EFSRTII_proyecto.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.EFSRTII_proyecto.model.EstadoRegistro;
import com.cibertec.EFSRTII_proyecto.model.Pedido;
import com.cibertec.EFSRTII_proyecto.repository.ClienteRepository;
import com.cibertec.EFSRTII_proyecto.service.PedidoService;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    private final ClienteRepository clienteRepository;

    public PedidoController(PedidoService service, ClienteRepository clienteRepository) {
        this.service = service;
        this.clienteRepository = clienteRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", service.listar());
        Pedido pedido = new Pedido();
        pedido.setTotal(BigDecimal.ZERO);
        model.addAttribute("pedido", pedido);
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("estados", EstadoRegistro.values());
        return "pedido/lista";
    }

    @PostMapping
    public String guardar(Pedido pedido) {
        service.guardar(pedido);
        return "redirect:/pedidos";
    }
}