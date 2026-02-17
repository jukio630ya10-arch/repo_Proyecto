package com.cibertec.EFSRTII_proyecto.service;

import java.util.List;

public interface CrudService<T> {
    List<T> listar();
    T guardar(T entidad);
}