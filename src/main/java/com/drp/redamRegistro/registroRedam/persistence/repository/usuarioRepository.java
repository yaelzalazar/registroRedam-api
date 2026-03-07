//insert, update, delete

package com.drp.redamRegistro.registroRedam.persistence.repository;

import com.drp.redamRegistro.registroRedam.persistence.entities.usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

public interface usuarioRepository extends JpaRepository<usuarios, Integer> {
}