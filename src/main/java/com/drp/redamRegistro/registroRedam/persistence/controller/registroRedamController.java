package com.drp.redamRegistro.registroRedam.persistence.controller;

import com.drp.redamRegistro.registroRedam.persistence.dto.*;
import com.drp.redamRegistro.registroRedam.persistence.service.registroRedamService;
import com.drp.redamRegistro.registroRedam.persistence.utils.ApiResponse;
import com.drp.redamRegistro.registroRedam.persistence.dto.deudorResponse;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/registro-redam")

public class registroRedamController {

    private final registroRedamService registroRedamService;

    public registroRedamController(registroRedamService registroRedamService) {
        this.registroRedamService = registroRedamService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<registroRedamResponse>> crear(
            @Valid @RequestBody registroRedamRequest request) {
        return ResponseEntity.ok(registroRedamService.crear(request));
    }
    @PostMapping("/deudor")
    public ResponseEntity<ApiResponse<deudorResponse>> crearDeudor(
            @Valid @RequestBody deudorRequest request
    ) {
        return ResponseEntity.ok(
                registroRedamService.crearDeudor(request)
        );
    }

    //================================Buscar por dni+nombre+apellido===================================================
    @GetMapping
    public ResponseEntity<ApiResponse<List<registroRedamResponse>>> buscar(
            @RequestParam String dni,
            @RequestParam String nombre,
            @RequestParam String apellido) {

        List<registroRedamResponse> resultados =
                registroRedamService.buscar(dni, nombre, apellido);

        return ResponseEntity.ok(
                new ApiResponse<>(true, 200,
                        "Resultados encontrados", resultados));
    }
    //========================================Buscar por dni solo======================================================
    @GetMapping("/deudor/{dni}/expedientes")
    public ResponseEntity<ApiResponse<List<registroRedamResponse>>> listarPorDni(
            @PathVariable String dni) {

        return ResponseEntity.ok(
                new ApiResponse<>(true, 200,
                        "Expedientes encontrados",
                        registroRedamService.listarExpedientesPorDni(dni)));
    }
    //========================buscar por expediente====================================================================
    @GetMapping("/expediente/{numero}")
    public ResponseEntity<ApiResponse<List<registroRedamResponse>>> buscarPorExpediente(
            @PathVariable String numero) {

        return ResponseEntity.ok(
                new ApiResponse<>(true, 200,
                        "Registros encontrados",
                        registroRedamService.buscarPorNumeroExpediente(numero)));
    }
    //=================================-Modificar======================================================================
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<registroRedamResponse>> actualizarRegistroRedam(
            @PathVariable Long id,
            @Valid @RequestBody registroRedamRequest request
    ) {
        return ResponseEntity.ok(
                registroRedamService.actualizar(id, request)
        );
    }
    // ===================================eliminar=====================================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok(registroRedamService.eliminar(id));
    }

    // ================================Recuperar los tribunales de la base=============================================
    @GetMapping("/tribunales")
    public ResponseEntity<ApiResponse<List<tribunalResponse>>> listarTribunales() {
        return ResponseEntity.ok(
                registroRedamService.listarTribunales()
        );
    }
    //================================Detalle completo (como la api vieja de redam)=====================================
    @GetMapping("/redam/deudores/detalles")
    public deudorDetalleResponse obtenerDetalle(@RequestParam String dni) {
        return registroRedamService.obtenerDetallePorDni(dni);
    }

}