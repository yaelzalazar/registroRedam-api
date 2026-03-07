//Este nos permite guardar la auditoria en la base de datos
package com.drp.redamRegistro.registroRedam.persistence.repository;

import com.drp.redamRegistro.registroRedam.persistence.entities.auditoriaModificado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface auditoriaModificadoRepository
        extends JpaRepository<auditoriaModificado, Long> {
}
