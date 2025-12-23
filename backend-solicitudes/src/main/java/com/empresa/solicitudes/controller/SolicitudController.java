package com.empresa.solicitudes.controller;

import com.empresa.solicitudes.dto.SolicitudRequestDTO;
import com.empresa.solicitudes.dto.SolicitudResponseDTO;
import com.empresa.solicitudes.service.SolicitudService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/solicitudes")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Solicitudes", description = "API para gestionar solicitudes de servicio")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @Operation(summary = "Crear solicitud", description = "Crea una nueva solicitud de servicio")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Solicitud creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<SolicitudResponseDTO> crear(@Valid @RequestBody SolicitudRequestDTO request) {
        log.info("POST /api/solicitudes - Crear solicitud");
        SolicitudResponseDTO response = solicitudService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Obtener solicitud", description = "Obtiene una solicitud específica por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Solicitud encontrada"),
            @ApiResponse(responseCode = "404", description = "Solicitud no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<SolicitudResponseDTO> obtener(@PathVariable Long id) {
        log.info("GET /api/solicitudes/{} - Obtener solicitud", id);
        SolicitudResponseDTO response = solicitudService.obtener(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Actualizar solicitud", description = "Actualiza una solicitud existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Solicitud actualizada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Solicitud no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SolicitudResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody SolicitudRequestDTO request) {
        log.info("PUT /api/solicitudes/{} - Actualizar solicitud", id);
        SolicitudResponseDTO response = solicitudService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Listar solicitudes", description = "Lista solicitudes con filtros opcionales por estado y/o categoría")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de solicitudes"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<SolicitudResponseDTO>> listar(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String categoria) {
        log.info("GET /api/solicitudes - Listar con filtros estado={}, categoria={}", estado, categoria);
        List<SolicitudResponseDTO> response = solicitudService.listar(estado, categoria);
        return ResponseEntity.ok(response);
    }
}
