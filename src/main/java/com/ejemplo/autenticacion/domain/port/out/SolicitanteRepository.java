package com.ejemplo.autenticacion.domain.port.out;

import com.ejemplo.autenticacion.domain.model.Solicitante;

import java.util.List;
import java.util.Optional;

public interface SolicitanteRepository {

    boolean existePorCorreoElectronico(String correoElectronico);

    boolean existePorCorreoElectronicoYDistintoId(String correoElectronico, Long id);

    Solicitante guardar(Solicitante solicitante);

    List<Solicitante> listar();

    Optional<Solicitante> buscarPorId(Long id);

    void eliminar(Long id);
}
