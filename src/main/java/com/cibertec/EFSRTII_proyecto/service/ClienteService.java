package com.cibertec.EFSRTII_proyecto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cibertec.EFSRTII_proyecto.model.Cliente;
import com.cibertec.EFSRTII_proyecto.repository.ClienteRepository;

@Service
public class ClienteService implements CrudService<Cliente> {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Override
    public Cliente guardar(Cliente entidad) {
        return repository.save(entidad);
    }
}