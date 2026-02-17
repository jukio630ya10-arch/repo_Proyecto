package com.cibertec.EFSRTII_proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.EFSRTII_proyecto.model.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}