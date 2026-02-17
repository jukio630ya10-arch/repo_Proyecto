package com.cibertec.EFSRTII_proyecto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cibertec.EFSRTII_proyecto.repository.ClienteRepository;
import com.cibertec.EFSRTII_proyecto.repository.PedidoRepository;
import com.cibertec.EFSRTII_proyecto.repository.ProductoRepository;
import com.cibertec.EFSRTII_proyecto.repository.ReservaRepository;

@Controller
public class HomeController {

    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final PedidoRepository pedidoRepository;
    private final ReservaRepository reservaRepository;

    public HomeController(ClienteRepository clienteRepository,
                          ProductoRepository productoRepository,
                          PedidoRepository pedidoRepository,
                          ReservaRepository reservaRepository) {
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
        this.pedidoRepository = pedidoRepository;
        this.reservaRepository = reservaRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("clientes", clienteRepository.count());
        model.addAttribute("productos", productoRepository.count());
        model.addAttribute("pedidos", pedidoRepository.count());
        model.addAttribute("reservas", reservaRepository.count());
        return "index";
    }
}