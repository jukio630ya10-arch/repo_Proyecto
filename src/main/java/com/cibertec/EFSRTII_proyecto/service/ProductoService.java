package com.cibertec.EFSRTII_proyecto.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cibertec.EFSRTII_proyecto.model.Producto;
import com.cibertec.EFSRTII_proyecto.repository.ProductoRepository;


@Service
public class ProductoService implements CrudService<Producto> {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Producto> listar() {
        return repository.findAll();
    }

    @Override
    public Producto guardar(Producto entidad) {
        return repository.save(entidad);
    }
}