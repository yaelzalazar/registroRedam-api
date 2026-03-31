package com.drp.redamRegistro.registroRedam.persistence.repository;

import com.drp.redamRegistro.registroRedam.persistence.entities.registroRedam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface registroRedamRepository extends JpaRepository<registroRedam, Long> {

    //Buscar por dni, nombre, apellido
    List<registroRedam>
    findByExpediente_Deudor_DocDeudorAndExpediente_Deudor_NombresDeudorContainingIgnoreCaseAndExpediente_Deudor_ApellidosDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
            String dni,
            String nombre,
            String apellido
    );
    //Buscar por dni
    List<registroRedam>
    findByExpediente_Deudor_DocDeudorAndFechaBajaDeudorIsNull(
            String docDeudor
    );
    //Buscar por nro expediente
    List<registroRedam>
    findByExpediente_NumeroExpedienteAndFechaBajaDeudorIsNull(
            String numeroExpediente
    );
    //Buscar solo por nombre y apellido
    List<registroRedam>
    findByExpediente_Deudor_NombresDeudorContainingIgnoreCaseAndExpediente_Deudor_ApellidosDeudorContainingIgnoreCaseAndFechaBajaDeudorIsNull(
            String nombre,
            String apellido
    );
    //"¿Existe algún registro activo (no dado de baja) para este DNI?"
    boolean existsByExpediente_Deudor_DocDeudorAndFechaBajaDeudorIsNull(String docDeudor);

}


