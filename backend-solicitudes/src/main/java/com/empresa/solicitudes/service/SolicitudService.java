package com.empresa.solicitudes.service;

import com.empresa.solicitudes.dto.SolicitudRequestDTO;
import com.empresa.solicitudes.dto.SolicitudResponseDTO;
import com.empresa.solicitudes.entity.Solicitud;
import com.empresa.solicitudes.exception.SolicitudNotFoundException;
import com.empresa.solicitudes.repository.SolicitudRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;

    public SolicitudService(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    public SolicitudResponseDTO crear(SolicitudRequestDTO request) {
        log.info("[empresa] Creando solicitud con título: {}", request.getTitulo());

        Solicitud s = new Solicitud();
        s.setTitulo(request.getTitulo());
        s.setDescripcion(request.getDescripcion());
        s.setCategoria(request.getCategoria());
        s.setEstado(request.getEstado());
        var ahora = LocalDateTime.now();
        s.setFechaCreacion(ahora);
        s.setFechaActualizacion(ahora);

        Solicitud guardada = solicitudRepository.save(s);
        return SolicitudResponseDTO.fromEntity(guardada);
    }

    public SolicitudResponseDTO obtener(Long id) {
        log.info("[empresa] Obteniendo solicitud con ID: {}", id);
        Solicitud s = solicitudRepository.findById(id)
                .orElseThrow(() -> new SolicitudNotFoundException(id));
        return SolicitudResponseDTO.fromEntity(s);
    }

    public SolicitudResponseDTO actualizar(Long id, SolicitudRequestDTO request) {
        log.info("[empresa] Actualizando solicitud con ID: {}", id);
        Solicitud s = solicitudRepository.findById(id)
                .orElseThrow(() -> new SolicitudNotFoundException(id));

        s.setTitulo(request.getTitulo());
        s.setDescripcion(request.getDescripcion());
        s.setCategoria(request.getCategoria());
        s.setEstado(request.getEstado());
        s.setFechaActualizacion(LocalDateTime.now());

        Solicitud guardada = solicitudRepository.save(s);
        return SolicitudResponseDTO.fromEntity(guardada);
    }

    public List<SolicitudResponseDTO> listar(String estado, String categoria) {
        log.info("[empresa] Listando solicitudes. estado={}, categoria={}", estado, categoria);

        // Versión simple: sin filtros en BD, filtra en memoria.
        List<Solicitud> lista = solicitudRepository.findAll();

        return lista.stream()
                .filter(s -> estado == null || estado.isBlank() || s.getEstado().equalsIgnoreCase(estado))
                .filter(s -> categoria == null || categoria.isBlank() || s.getCategoria().equalsIgnoreCase(categoria))
                .map(SolicitudResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public void eliminar(Long id) {
        log.info("[empresa] Eliminando solicitud con ID: {}", id);
        if (!solicitudRepository.existsById(id)) {
            throw new SolicitudNotFoundException(id);
        }
        solicitudRepository.deleteById(id);
    }
}
