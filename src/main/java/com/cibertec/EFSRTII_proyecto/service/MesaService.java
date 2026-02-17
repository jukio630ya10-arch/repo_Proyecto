package com.cibertec.EFSRTII_proyecto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cibertec.EFSRTII_proyecto.model.Mesa;
import com.cibertec.EFSRTII_proyecto.repository.MesaRepository;

@Service
public class MesaService implements CrudService<Mesa> {
    private final MesaRepository repository;

    public MesaService(MesaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Mesa> listar() {
        return repository.findAll();
    }

    @Override
    public Mesa guardar(Mesa entidad) {
        return repository.save(entidad);
    }
}