package com.cibertec.EFSRTII_proyecto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cibertec.EFSRTII_proyecto.model.Categoria;
import com.cibertec.EFSRTII_proyecto.model.EstadoRegistro;
import com.cibertec.EFSRTII_proyecto.model.Producto;
import com.cibertec.EFSRTII_proyecto.repository.CategoriaRepository;
import com.cibertec.EFSRTII_proyecto.service.CategoriaService;
import com.cibertec.EFSRTII_proyecto.service.ProductoService;

@Controller
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService service;
    private final CategoriaRepository categoriaRepository;

    public ProductoController(ProductoService service, CategoriaRepository categoriaRepository) {
        this.service = service;
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", service.listar());
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("estados", EstadoRegistro.values());
        return "producto/lista";
    }

    @PostMapping
    public String guardar(Producto producto) {
        service.guardar(producto);
        return "redirect:/productos";
    }
}
