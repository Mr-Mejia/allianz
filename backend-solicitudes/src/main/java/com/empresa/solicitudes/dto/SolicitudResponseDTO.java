package com.empresa.solicitudes.dto;

import com.empresa.solicitudes.entity.Solicitud;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class SolicitudResponseDTO {

    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    public static SolicitudResponseDTO fromEntity(Solicitud s) {
        // Usa el constructor que genera @AllArgsConstructor
        return new SolicitudResponseDTO(
                s.getId(),
                s.getTitulo(),
                s.getDescripcion(),
                s.getCategoria(),
                s.getEstado(),
                s.getFechaCreacion(),
                s.getFechaActualizacion()
        );
    }
}
