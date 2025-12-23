package com.empresa.solicitudes.repository;

import com.empresa.solicitudes.entity.Solicitud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {

    Page<Solicitud> findByEstadoContainingIgnoreCaseAndCategoriaContainingIgnoreCaseAndFechaCreacionBetween(
            String estado,
            String categoria,
            LocalDateTime fechaDesde,
            LocalDateTime fechaHasta,
            Pageable pageable
    );
}
