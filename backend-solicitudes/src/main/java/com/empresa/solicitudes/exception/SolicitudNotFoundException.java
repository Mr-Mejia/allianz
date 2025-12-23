package com.empresa.solicitudes.exception;

public class SolicitudNotFoundException extends RuntimeException {
    public SolicitudNotFoundException(Long id) {
        super("Solicitud con ID " + id + " no encontrada");
    }
}
