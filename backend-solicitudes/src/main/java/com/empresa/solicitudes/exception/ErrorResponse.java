package com.empresa.solicitudes.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private int codigo;
    private String mensaje;
    private String path;
    private LocalDateTime timestamp;
    private List<String> detalles;

    public ErrorResponse(int codigo, String mensaje, String path) {
        this.codigo = codigo;
        this.mensaje = mensaje;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }

    void setDetalles(List<String> detalles) {
        throw new UnsupportedOperationException("No soportado.");
    }
}
