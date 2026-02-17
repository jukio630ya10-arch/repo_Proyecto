package com.cibertec.EFSRTII_proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.EFSRTII_proyecto.model.DetallePedido;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {
}