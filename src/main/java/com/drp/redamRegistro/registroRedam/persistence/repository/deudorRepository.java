package com.drp.redamRegistro.registroRedam.persistence.repository;

import com.drp.redamRegistro.registroRedam.persistence.entities.deudor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface deudorRepository extends JpaRepository<deudor, Long> {

    Optional<deudor> findByDocDeudor(String docDeudor);

    boolean existsByDocDeudor(String docDeudor);
}
