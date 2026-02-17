package com.cibertec.EFSRTII_proyecto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cibertec.EFSRTII_proyecto.model.Reserva;
import com.cibertec.EFSRTII_proyecto.repository.ReservaRepository;

@Service
public class ReservaService implements CrudService<Reserva> {
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Reserva> listar() {
        return repository.findAll();
    }

    @Override
    public Reserva guardar(Reserva entidad) {
        return repository.save(entidad);
    }
}