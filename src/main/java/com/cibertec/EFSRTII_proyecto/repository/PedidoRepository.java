package com.cibertec.EFSRTII_proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.EFSRTII_proyecto.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}