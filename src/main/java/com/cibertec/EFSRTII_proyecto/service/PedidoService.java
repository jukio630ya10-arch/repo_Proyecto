package com.cibertec.EFSRTII_proyecto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cibertec.EFSRTII_proyecto.model.Pedido;
import com.cibertec.EFSRTII_proyecto.repository.PedidoRepository;

@Service
public class PedidoService implements CrudService<Pedido> {
    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Pedido> listar() {
        return repository.findAll();
    }

    @Override
    public Pedido guardar(Pedido entidad) {
        return repository.save(entidad);
    }
}