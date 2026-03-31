package com.drp.redamRegistro.registroRedam.persistence.service;

import com.drp.redamRegistro.registroRedam.persistence.dto.*;
import com.drp.redamRegistro.registroRedam.persistence.entities.*;
import com.drp.redamRegistro.registroRedam.persistence.exceptions.MissingFieldException;
import com.drp.redamRegistro.registroRedam.persistence.exceptions.ResourceNotFoundException;
import com.drp.redamRegistro.registroRedam.persistence.repository.*;
import com.drp.redamRegistro.registroRedam.persistence.utils.ApiResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class registroRedamService {

    private final registroRedamRepository registroRepository;
    private final provinciaRepository provinciaRepository;
    private final tribunalRepository tribunalRepository;
    private final deudorRepository deudorRepository;
    private final expedienteRepository expedienteRepository;
    private final auditoriaModificadoRepository auditoriaRepository;

    public registroRedamService(
            registroRedamRepository registroRepository,
            provinciaRepository provinciaRepository,
            tribunalRepository tribunalRepository,
            deudorRepository deudorRepository,
            expedienteRepository expedienteRepository,
            auditoriaModificadoRepository auditoriaRepository
    ) {
        this.registroRepository = registroRepository;
        this.provinciaRepository = provinciaRepository;
        this.tribunalRepository = tribunalRepository;
        this.deudorRepository = deudorRepository;
        this.expedienteRepository = expedienteRepository;
        this.auditoriaRepository = auditoriaRepository;
    }

    private String toUpper(String valor) {
        return valor == null ? null : valor.toUpperCase();
    }

    //================================= CREAR DEUDOR ==================================================================
    @Transactional
    public ApiResponse<deudorResponse> crearDeudor(deudorRequest request) {

        String dni = toUpper(request.getDocDeudor());

        //Validación
        if (dni == null || dni.isBlank()) {
            throw new MissingFieldException("El DNI es obligatorio");
        }

        //Buscar si existe deudor
        deudor existente = deudorRepository.findByDocDeudor(dni).orElse(null);

        if (existente != null) {

         //Verificar si tiene registros activos
            boolean tieneActivos = registroRepository.existsByExpediente_Deudor_DocDeudorAndFechaBajaDeudorIsNull(dni);

            if (tieneActivos) {
                return new ApiResponse<>(
                        false,
                        200,
                        "El deudor ya existe",
                        mapToDeudorDTO(existente)
                );
            }

         //Caso: existe pero todos sus registros están dados de baja
            return new ApiResponse<>(
                    true,
                    200,
                    "Deudor reutilizado (no tiene registros activos)",
                    mapToDeudorDTO(existente)
            );
        }

        //Crear nuevo
        deudor nuevo = new deudor();
        nuevo.setTipoDocDeudor(toUpper(request.getTipoDocDeudor()));
        nuevo.setDocDeudor(dni);
        nuevo.setNombresDeudor(toUpper(request.getNombresDeudor()));
        nuevo.setApellidosDeudor(toUpper(request.getApellidosDeudor()));

        return new ApiResponse<>(
                true,
                200,
                "Deudor creado correctamente",
                mapToDeudorDTO(deudorRepository.save(nuevo))
        );
    }

    //============================ CREAR REGISTRO ======================================================================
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

        return new ApiResponse<>(
                true,
                200,
                "Registro creado correctamente",
                mapToRegistroDTO(registroRepository.save(registro))
        );
    }

    //===================================== BUSCAR ====================================================================
    public List<registroRedamResponse> buscar(String dni, String nombre, String apellido) {

        List<registroRedam> resultados =
                registroRepository
                        .findByExpediente_Deudor_DocDeudorAndExpediente_Deudor_NombresDeudorContainingIgnoreCaseAndExpediente_Deudor_ApellidosDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
                                dni, nombre, apellido);

        if (resultados.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron resultados");
        }

        return resultados.stream()
                .map(this::mapToRegistroDTO)
                .toList();
    }
    //===================================LISTAR EXPEDIENTE SOLO POR DNI=================================================
    public List<registroRedamResponse> listarExpedientesPorDni(String dni) {

        List<registroRedam> registros =
                registroRepository.findByExpediente_Deudor_DocDeudorAndFechaBajaDeudorIsNull(dni);

        if (registros.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron expedientes activos");
        }

        return registros.stream()
                .map(this::mapToRegistroDTO)
                .toList();
    }
    //===================================LISTAR POR NRO EXPEDIENTE======================================================
    public List<registroRedamResponse> buscarPorNumeroExpediente(String numero) {

        List<registroRedam> registros =
                registroRepository.findByExpediente_NumeroExpedienteAndFechaBajaDeudorIsNull(numero);

        if (registros.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron registros");
        }

        return registros.stream()
                .map(this::mapToRegistroDTO)
                .toList();
    }

    // =============================================== ACTUALIZAR =====================================================
    @Transactional
    public ApiResponse<registroRedamResponse> actualizar(Long id, registroRedamRequest request) {

        registroRedam registro = registroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado"));

        if (registro.getFechaBajaDeudor() != null) {
            throw new MissingFieldException("No se puede modificar un registro dado de baja");
        }

        deudor deudor = registro.getExpediente().getDeudor();

        //==================== DNI ====================
        String nuevoDni = toUpper(request.getDniDeudor());
        String dniActual = deudor.getDocDeudor();

        //VALIDACIÓN
        if (nuevoDni == null || nuevoDni.isBlank()) {
            throw new MissingFieldException("El DNI no puede ser vacío");
        }

        if (!Objects.equals(dniActual, nuevoDni)) {

            deudorRepository.findByDocDeudor(nuevoDni).ifPresent(d -> {
                if (!d.getId().equals(deudor.getId())) {
                    throw new MissingFieldException("Ya existe un deudor con ese DNI");
                }
            });

            auditarCambio(registro, "dni_deudor", dniActual, nuevoDni);
            deudor.setDocDeudor(nuevoDni);
        }

        // ==================== TIPO DOC ====================
        if (!Objects.equals(deudor.getTipoDocDeudor(), toUpper(request.getTipoDocDeudor()))) {
            auditarCambio(registro, "tipo_doc_deudor",
                    deudor.getTipoDocDeudor(), request.getTipoDocDeudor());
            deudor.setTipoDocDeudor(toUpper(request.getTipoDocDeudor()));
        }

        // ==================== NOMBRE ====================
        if (!Objects.equals(deudor.getNombresDeudor(), toUpper(request.getNombreDeudor()))) {
            auditarCambio(registro, "nombre_deudor",
                    deudor.getNombresDeudor(), request.getNombreDeudor());
            deudor.setNombresDeudor(toUpper(request.getNombreDeudor()));
        }

        // ==================== APELLIDO ====================
        if (!Objects.equals(deudor.getApellidosDeudor(), toUpper(request.getApellidoDeudor()))) {
            auditarCambio(registro, "apellido_deudor",
                    deudor.getApellidosDeudor(), request.getApellidoDeudor());
            deudor.setApellidosDeudor(toUpper(request.getApellidoDeudor()));
        }

        deudorRepository.save(deudor);

        // ==================== CAMPOS DEL REGISTRO ====================
        //Para modificar el expediente
        expediente expediente = registro.getExpediente();

        String nuevoNumeroExpediente = toUpper(request.getNumeroExpediente());

        if (!Objects.equals(expediente.getNumeroExpediente(), nuevoNumeroExpediente)) {

            auditarCambio(
                    registro,
                    "numero_expediente",
                    expediente.getNumeroExpediente(),
                    request.getNumeroExpediente()
            );

            expediente.setNumeroExpediente(nuevoNumeroExpediente);
            expedienteRepository.save(expediente);
        }

        actualizarCampo(registro, "motivo", registro.getMotivo(), request.getMotivo(), registro::setMotivo);
        actualizarCampo(registro, "monto", registro.getMonto(), request.getMonto(), registro::setMonto);
        actualizarCampo(registro, "banco", registro.getBanco(), request.getBanco(), registro::setBanco);
        actualizarCampo(registro, "nombre_demandante", registro.getNombreDemandante(), request.getNombreDemandante(), registro::setNombreDemandante);
        actualizarCampo(registro, "apellido_demandante", registro.getApellidoDemandante(), request.getApellidoDemandante(), registro::setApellidoDemandante);
        actualizarCampo(registro, "tipo_doc_demandante", registro.getTipoDocDemandante(), request.getTipoDocDemandante(), registro::setTipoDocDemandante);
        actualizarCampo(registro, "dni_demandante", registro.getDniDemandante(), request.getDniDemandante(), registro::setDniDemandante);
        actualizarCampo(registro, "observaciones", registro.getObservaciones(), request.getObservaciones(), registro::setObservaciones);

        registroRedam actualizado = registroRepository.save(registro);

        return new ApiResponse<>(
                true,
                200,
                "Registro actualizado correctamente",
                mapToRegistroDTO(actualizado)
        );
    }

    private void actualizarCampo(
            registroRedam registro,
            String campo,
            String actual,
            String nuevo,
            java.util.function.Consumer<String> setter
    ) {
        String nuevoUpper = toUpper(nuevo);

        if (!Objects.equals(actual, nuevoUpper)) {
            auditarCambio(registro, campo, actual, nuevo);
            setter.accept(nuevoUpper);
        }
    }

    // ============================ ELIMINAR ============================
    @Transactional
    public ApiResponse<Void> eliminar(Long id) {

        registroRedam registro = registroRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado"));

        registro.setFechaBajaDeudor(OffsetDateTime.now());
        registro.setEliminado("DEUDOR ELIMINADO");
        registroRepository.save(registro);

        return new ApiResponse<>(true, 200, "Registro eliminado correctamente", null);
    }

    // ============================ LISTAR TRIBUNALES ============================

    public ApiResponse<List<tribunalResponse>> listarTribunales() {

        List<tribunales> lista = tribunalRepository.findAll();

        if (lista.isEmpty()) {
            throw new ResourceNotFoundException("No hay tribunales cargados");
        }

        List<tribunalResponse> response = lista.stream()
                .map(this::mapToTribunalDTO)
                .toList();

        return new ApiResponse<>(
                true,
                200,
                "Tribunales encontrados",
                response
        );
    }
    //==================Redam detalle completo como la api vieja========================================================
    public Object obtenerDetallePorDni(String dni){

        String dniUpper = toUpper(dni);

        List<registroRedam> registros =
                registroRepository.findByExpediente_Deudor_DocDeudorAndFechaBajaDeudorIsNull(dniUpper);

        return armarRespuestaDetalle(registros, dniUpper);
    }
    //------------buscar por diferentes campos--------------------------------------------------------
    public Object obtenerDetalleFlexible(String dni, String nombre, String apellido) {

        String dniUpper = toUpper(dni);
        String nombreUpper = toUpper(nombre);
        String apellidoUpper = toUpper(apellido);

        List<registroRedam> registros;

        //Caso 1: solo DNI
        if (dniUpper != null && !dniUpper.isBlank()
                && (nombreUpper == null || nombreUpper.isBlank())
                && (apellidoUpper == null || apellidoUpper.isBlank())) {

            registros = registroRepository
                    .findByExpediente_Deudor_DocDeudorAndFechaBajaDeudorIsNull(dniUpper);

            //Caso 2: nombre + apellido
        } else if ((dniUpper == null || dniUpper.isBlank())
                && nombreUpper != null && apellidoUpper != null) {

            registros = registroRepository
                    .findByExpediente_Deudor_NombresDeudorContainingIgnoreCaseAndExpediente_Deudor_ApellidosDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
                            nombreUpper, apellidoUpper
                    );

            //Caso 3: dni + nombre + apellido
        } else {

            registros = registroRepository
                    .findByExpediente_Deudor_DocDeudorAndExpediente_Deudor_NombresDeudorContainingIgnoreCaseAndExpediente_Deudor_ApellidosDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
                            dniUpper, nombreUpper, apellidoUpper
                    );
        }

        return armarRespuestaDetalle(registros, dniUpper);
    }

    //==============================================================================================
    private Object armarRespuestaDetalle(List<registroRedam> registros, String dni) {

        deudorDetalleResponse response = new deudorDetalleResponse();
        response.setFlag(true);
        response.setFechaHoraConsulta(
                java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
                        .format(java.time.LocalDateTime.now())
        );

        List<deudorDetalleResponse.contenidoDetalle> contenido = new java.util.ArrayList<>();

        if (registros.isEmpty()) {

            errorResponse error = new errorResponse();
            error.setFlag(false);
            error.setFechaHoraConsulta(response.getFechaHoraConsulta());
            error.setStatus(200);
            error.setError("OK");
            error.setMensaje("No se han encontrado resultados");

            return error;
        }

        response.setEsDeudor("Sí");

        int i = 0;

        for (registroRedam r : registros) {

            deudorDetalleResponse.contenidoDetalle item =
                    new deudorDetalleResponse.contenidoDetalle();

            item.setRegistro(i++);
            item.setId(r.getId());
            item.setProvincia(r.getProvincia().getProvincia());
            item.setTribunal(r.getExpediente().getTribunal().getTribunal());

            item.setNombreDeudor(r.getExpediente().getDeudor().getNombresDeudor());
            item.setApellidoDeudor(r.getExpediente().getDeudor().getApellidosDeudor());
            item.setTipoDocDeudor(r.getExpediente().getDeudor().getTipoDocDeudor());
            item.setDniDeudor(r.getExpediente().getDeudor().getDocDeudor());

            item.setNumeroExpediente(r.getExpediente().getNumeroExpediente());
            item.setMotivo(r.getMotivo());
            item.setMonto(r.getMonto());
            item.setBanco(r.getBanco());

            item.setNombreDemandante(r.getNombreDemandante());
            item.setApellidoDemandante(r.getApellidoDemandante());
            item.setTipoDocDemandante(r.getTipoDocDemandante());
            item.setDniDemandante(r.getDniDemandante());

            item.setObservaciones(r.getObservaciones());

            String fechaAlta = r.getFechaAltaDeudor() != null
                    ? r.getFechaAltaDeudor()
                    .format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                    : "-";

            item.setAlta(fechaAlta);

            contenido.add(item);
        }

        response.setContenido(contenido);
        return response;
    }

    // ============================ MAPS ============================
    private deudorResponse mapToDeudorDTO(deudor entidad) {
        deudorResponse dto = new deudorResponse();
        dto.setId(entidad.getId());
        dto.setTipoDocDeudor(entidad.getTipoDocDeudor());
        dto.setDocDeudor(entidad.getDocDeudor());
        dto.setNombresDeudor(entidad.getNombresDeudor());
        dto.setApellidosDeudor(entidad.getApellidosDeudor());
        return dto;
    }
//==============================================================================================
    private registroRedamResponse mapToRegistroDTO(registroRedam registro) {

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
    //=====================================================================================================
    private void auditarCambio(registroRedam registro, String campo, String anterior, String nuevo) {

        auditoriaModificado audit = new auditoriaModificado();
        audit.setRegistroRedam(registro);
        audit.setCampoModificado(campo);
        audit.setValorAnterior(anterior);
        audit.setValorNuevo(nuevo);
        audit.setFechaModificacion(OffsetDateTime.now());

        auditoriaRepository.save(audit);
    }

    //=======================================================================================================
    private tribunalResponse mapToTribunalDTO(tribunales entidad) {

        tribunalResponse dto = new tribunalResponse();
        dto.setId(entidad.getId());
        dto.setProvincia(entidad.getProvincia().getProvincia());
        dto.setTribunal(entidad.getTribunal());

        return dto;
    }

}