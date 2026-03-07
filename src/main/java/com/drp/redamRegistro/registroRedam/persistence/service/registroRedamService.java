package com.drp.redamRegistro.registroRedam.persistence.service;

import com.drp.redamRegistro.registroRedam.persistence.dto.deudorRequest;
import com.drp.redamRegistro.registroRedam.persistence.dto.registroRedamRequest;
import com.drp.redamRegistro.registroRedam.persistence.dto.registroRedamResponse;
import com.drp.redamRegistro.registroRedam.persistence.entities.*;
import com.drp.redamRegistro.registroRedam.persistence.exceptions.MissingFieldException;
import com.drp.redamRegistro.registroRedam.persistence.exceptions.ResourceNotFoundException;
import com.drp.redamRegistro.registroRedam.persistence.repository.*;
import com.drp.redamRegistro.registroRedam.persistence.utils.ApiResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class registroRedamService {

    private final registroRedamRepository registroRepository;
    private final provinciaRepository provinciaRepository;
    private final tribunalRepository tribunalRepository;
    private final deudorRepository deudorRepository;
    private final expedienteRepository expedienteRepository;

    public registroRedamService(
            registroRedamRepository registroRepository,
            provinciaRepository provinciaRepository,
            tribunalRepository tribunalRepository,
            deudorRepository deudorRepository,
            expedienteRepository expedienteRepository
    ) {
        this.registroRepository = registroRepository;
        this.provinciaRepository = provinciaRepository;
        this.tribunalRepository = tribunalRepository;
        this.deudorRepository = deudorRepository;
        this.expedienteRepository = expedienteRepository;
    }

    private String toUpper(String valor) {
        return valor == null ? null : valor.toUpperCase();
    }

    // ==================== CREAR DEUDOR ====================
    @Transactional
    public ApiResponse<deudor> crearDeudor(deudorRequest request) {

        if (deudorRepository.existsByDocDeudor(request.getDocDeudor())) {

            deudor existente = deudorRepository
                    .findByDocDeudor(request.getDocDeudor())
                    .orElseThrow();

            return new ApiResponse<>(
                    false,
                    200,
                    "El deudor ya existe",
                    existente
            );
        }

        deudor nuevo = new deudor();
        nuevo.setTipoDocDeudor(toUpper(request.getTipoDocDeudor()));
        nuevo.setDocDeudor(toUpper(request.getDocDeudor()));
        nuevo.setNombresDeudor(toUpper(request.getNombresDeudor()));
        nuevo.setApellidosDeudor(toUpper(request.getApellidosDeudor()));

        deudor guardado = deudorRepository.save(nuevo);

        return new ApiResponse<>(
                true,
                200,
                "Deudor creado correctamente",
                guardado
        );
    }

    // ==================== CREAR REGISTRO ====================
    @Transactional
    public ApiResponse<registroRedamResponse> crear(registroRedamRequest request) {

        provincias provincia = provinciaRepository
                .findByProvinciaIgnoreCase(request.getProvincia())
                .orElseThrow(() -> new ResourceNotFoundException("Provincia no encontrada"));

        tribunales tribunal = tribunalRepository
                .findByTribunalIgnoreCase(request.getTribunal())
                .orElseThrow(() -> new ResourceNotFoundException("Tribunal no encontrado"));

        deudor deudor = deudorRepository
                .findByDocDeudor(request.getDniDeudor())
                .orElseThrow(() -> new ResourceNotFoundException("Deudor no encontrado"));

        var expedienteExistente = expedienteRepository
                .findByDeudor_IdAndTribunal_IdAndNumeroExpediente(
                        deudor.getId(),
                        tribunal.getId(),
                        request.getNumeroExpediente()
                );

        if (expedienteExistente.isPresent()) {
            return new ApiResponse<>(
                    false,
                    200,
                    "El expediente ya existe para este deudor en el tribunal indicado",
                    null
            );
        }

        expediente nuevoExpediente = new expediente();
        nuevoExpediente.setDeudor(deudor);
        nuevoExpediente.setTribunal(tribunal);
        nuevoExpediente.setNumeroExpediente(toUpper(request.getNumeroExpediente()));

        expedienteRepository.save(nuevoExpediente);

        registroRedam registro = new registroRedam();
        registro.setProvincia(provincia);
        registro.setExpediente(nuevoExpediente);

        registro.setMotivo(toUpper(request.getMotivo()));
        registro.setMonto(toUpper(request.getMonto()));
        registro.setBanco(toUpper(request.getBanco()));

        registro.setNombreDemandante(toUpper(request.getNombreDemandante()));
        registro.setApellidoDemandante(toUpper(request.getApellidoDemandante()));
        registro.setTipoDocDemandante(toUpper(request.getTipoDocDemandante()));
        registro.setDniDemandante(toUpper(request.getDniDemandante()));
        registro.setObservaciones(toUpper(request.getObservaciones()));

        registroRedamResponse dto = mapToDTO(registroRepository.save(registro));

        return new ApiResponse<>(
                true,
                200,
                "Registro creado correctamente",
                dto
        );
    }

    // ==================== BUSCAR ====================
    public List<registroRedamResponse> buscar(String dni, String nombre, String apellido) {

        if (dni == null || dni.isBlank()) {
            throw new MissingFieldException("DNI obligatorio");
        }

        List<registroRedam> resultados = registroRepository
                .findByExpediente_Deudor_DocDeudorAndExpediente_Deudor_NombresDeudorContainingIgnoreCaseAndExpediente_Deudor_ApellidosDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
                        dni,
                        nombre,
                        apellido
                );

        if (resultados.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron resultados");
        }

        return resultados.stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ==================== ELIMINAR ====================
    @Transactional
    public ApiResponse<Void> eliminar(Long id) {

        registroRedam registro = registroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado"));

        if (registro.getFechaBajaDeudor() != null) {
            throw new MissingFieldException("El registro ya se encuentra eliminado");
        }

        registro.setFechaBajaDeudor(OffsetDateTime.now());

        registroRepository.save(registro);

        return new ApiResponse<>(
                true,
                200,
                "Registro eliminado correctamente",
                null
        );
    }

    // ==================== MAP DTO ====================
    private registroRedamResponse mapToDTO(registroRedam registro) {

        registroRedamResponse dto = new registroRedamResponse();

        dto.setId(registro.getId());
        dto.setProvincia(registro.getProvincia().getProvincia());

        dto.setTribunal(registro.getExpediente().getTribunal().getTribunal());
        dto.setNumeroExpediente(registro.getExpediente().getNumeroExpediente());

        dto.setDniDeudor(registro.getExpediente().getDeudor().getDocDeudor());
        dto.setNombreDeudor(registro.getExpediente().getDeudor().getNombresDeudor());
        dto.setApellidoDeudor(registro.getExpediente().getDeudor().getApellidosDeudor());
        dto.setTipoDocDeudor(registro.getExpediente().getDeudor().getTipoDocDeudor());

        dto.setMotivo(registro.getMotivo());
        dto.setMonto(registro.getMonto());
        dto.setBanco(registro.getBanco());

        dto.setNombreDemandante(registro.getNombreDemandante());
        dto.setApellidoDemandante(registro.getApellidoDemandante());
        dto.setTipoDocDemandante(registro.getTipoDocDemandante());
        dto.setDniDemandante(registro.getDniDemandante());
        dto.setObservaciones(registro.getObservaciones());

        return dto;
    }
}