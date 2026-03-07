package com.drp.redamRegistro.registroRedam.persistence.repository;

import com.drp.redamRegistro.registroRedam.persistence.entities.provincias;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface provinciaRepository extends JpaRepository<provincias, Long> {

    Optional<provincias> findByProvinciaIgnoreCase(String provincia);

}