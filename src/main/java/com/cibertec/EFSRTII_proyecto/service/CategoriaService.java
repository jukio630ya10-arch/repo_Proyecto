package com.cibertec.EFSRTII_proyecto.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.EFSRTII_proyecto.model.Categoria;
import com.cibertec.EFSRTII_proyecto.repository.CategoriaRepository;

@Service
public class CategoriaService implements CrudService<Categoria> {
    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Categoria> listar() {
        return repository.findAll();
    }

    @Override
    public Categoria guardar(Categoria entidad) {
        return repository.save(entidad);
    }
}