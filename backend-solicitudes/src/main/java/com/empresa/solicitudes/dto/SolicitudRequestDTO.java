package com.empresa.solicitudes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SolicitudRequestDTO {

    @NotBlank(message = "El título es requerido")
    private String titulo;

    @NotBlank(message = "La descripción es requerida")
    private String descripcion;

    @NotBlank(message = "La categoría es requerida")
    private String categoria;

    @NotNull(message = "El estado es requerido")
    private String estado;

}
