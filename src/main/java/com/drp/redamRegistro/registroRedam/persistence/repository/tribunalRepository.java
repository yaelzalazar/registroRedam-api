package com.drp.redamRegistro.registroRedam.persistence.repository;


import com.drp.redamRegistro.registroRedam.persistence.entities.tribunales;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface tribunalRepository extends JpaRepository<tribunales, Long> {

    Optional<tribunales> findByTribunalIgnoreCase(String tribunal);

}