package com.drp.redamRegistro.registroRedam.persistence.repository;

import com.drp.redamRegistro.registroRedam.persistence.entities.registroRedam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface registroRedamRepository extends JpaRepository<registroRedam, Long> {

    List<registroRedam>
    findByExpediente_Deudor_DocDeudorAndExpediente_Deudor_NombresDeudorContainingIgnoreCaseAndExpediente_Deudor_ApellidosDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
            String dni,
            String nombre,
            String apellido
    );
}



/*package com.drp.redamRegistro.registroRedam.persistence.repository;

import java.util.List;

import com.drp.redamRegistro.registroRedam.persistence.entities.registroRedam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface registroRedamRepository extends JpaRepository<registroRedam, Long> {

    // ================= BUSCAR POR DNI + NOMBRE + APELLIDO =================
    List<registroRedam>
    findByDniDeudorAndNombreDeudorContainingIgnoreCaseAndApellidoDeudorContainingIgnoreCase(
            String dniDeudor,
            String nombreDeudor,
            String apellidoDeudor
    );

    List<registroRedam>
    findByDniDeudorAndNombreDeudorContainingIgnoreCaseAndApellidoDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
            String dniDeudor,
            String nombreDeudor,
            String apellidoDeudor
    );

    // ================= VALIDAR DUPLICADO DNI + EXPEDIENTE + TRIBUNAL =================
    boolean existsByDniDeudorAndNumeroExpedienteAndTribunal_Id(
            String dniDeudor,
            String numeroExpediente,
            Long tribunalId
    );
}
*/
