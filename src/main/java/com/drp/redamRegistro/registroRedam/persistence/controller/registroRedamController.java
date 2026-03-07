package com.drp.redamRegistro.registroRedam.persistence.controller;

import com.drp.redamRegistro.registroRedam.persistence.dto.deudorRequest;
import com.drp.redamRegistro.registroRedam.persistence.dto.registroRedamRequest;
import com.drp.redamRegistro.registroRedam.persistence.dto.registroRedamResponse;
import com.drp.redamRegistro.registroRedam.persistence.entities.deudor;
import com.drp.redamRegistro.registroRedam.persistence.entities.usuarios;
import com.drp.redamRegistro.registroRedam.persistence.service.registroRedamService;
import com.drp.redamRegistro.registroRedam.persistence.service.usuarioService;
import com.drp.redamRegistro.registroRedam.persistence.utils.ApiResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/registro-redam")
public class registroRedamController {

    private final usuarioService usuarioService;
    private final registroRedamService registroRedamService;

    public registroRedamController(
            usuarioService usuarioService,
            registroRedamService registroRedamService
    ) {
        this.usuarioService = usuarioService;
        this.registroRedamService = registroRedamService;
    }

    // ====================== USUARIOS ======================

    @PostMapping("/usuarios")
    public usuarios crearUsuario(@RequestBody usuarios usuario) {
        return usuarioService.crear(usuario);
    }

    @GetMapping("/usuarios")
    public List<usuarios> listarUsuarios() {
        return usuarioService.listar();
    }

    @PutMapping("/usuarios/{id}")
    public usuarios actualizarUsuario(
            @PathVariable Integer id,
            @RequestBody usuarios usuario
    ) {
        return usuarioService.actualizar(id, usuario);
    }

    @DeleteMapping("/usuarios/{id}")
    public void eliminarUsuario(@PathVariable Integer id) {
        usuarioService.eliminar(id);
    }

    // ====================== CREAR DEUDOR ======================

    @PostMapping("/deudor")
    public ResponseEntity<ApiResponse<deudor>> crearDeudor(
            @Valid @RequestBody deudorRequest request
    ) {
        ApiResponse<deudor> response = registroRedamService.crearDeudor(request);
        return ResponseEntity.ok(response);
    }

    // ====================== CREAR REGISTRO REDAM ======================

    @PostMapping
    public ResponseEntity<ApiResponse<registroRedamResponse>> crearRegistroRedam(
            @Valid @RequestBody registroRedamRequest request
    ) {

        ApiResponse<registroRedamResponse> response =
                registroRedamService.crear(request);

        return ResponseEntity.ok(response);
    }

    // ====================== BUSCAR ======================

    @GetMapping
    public ResponseEntity<ApiResponse<List<registroRedamResponse>>> buscarRegistroRedam(
            @RequestParam String dni,
            @RequestParam String nombre,
            @RequestParam String apellido
    ) {

        List<registroRedamResponse> resultados =
                registroRedamService.buscar(dni, nombre, apellido);

        ApiResponse<List<registroRedamResponse>> response =
                new ApiResponse<>(
                        true,
                        HttpStatus.OK.value(),
                        "Resultados encontrados",
                        resultados
                );

        return ResponseEntity.ok(response);
    }
    //=================================-Modificar====================================================
    /*@PutMapping("/{id}")
    public ResponseEntity<ApiResponse<registroRedamRequest>> actualizarRegistroRedam(
            @PathVariable Long id,
            @Valid @RequestBody registroRedamRequest request
    ) {

        registroRedamRequest actualizado = registroRedamService.actualizar(id, request);

        ApiResponse<registroRedamRequest> response = new ApiResponse<>(true, HttpStatus.OK.value(),
        "Registro actualizado correctamente",
        actualizado);

        return ResponseEntity.ok(response);
    }*/

    // ====================== ELIMINAR (BAJA LÓGICA) ======================

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarRegistro(
            @PathVariable Long id
    ) {

        ApiResponse<Void> response =
                registroRedamService.eliminar(id);

        return ResponseEntity.ok(response);
    }
}