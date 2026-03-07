package com.drp.redamRegistro.registroRedam.persistence.repository;

import com.drp.redamRegistro.registroRedam.persistence.entities.expediente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface expedienteRepository extends JpaRepository<expediente, Long> {

    Optional<expediente> findByDeudor_IdAndTribunal_IdAndNumeroExpediente(
            Long deudorId,
            Long tribunalId,
            String numeroExpediente
    );
}
