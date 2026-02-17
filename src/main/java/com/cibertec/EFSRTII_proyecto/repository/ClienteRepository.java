package com.cibertec.EFSRTII_proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.EFSRTII_proyecto.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}