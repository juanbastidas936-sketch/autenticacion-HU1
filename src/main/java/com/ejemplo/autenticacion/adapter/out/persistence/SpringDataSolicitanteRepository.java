package com.ejemplo.autenticacion.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataSolicitanteRepository extends JpaRepository<SolicitanteJpaEntity, Long> {

    boolean existsByCorreoElectronico(String correoElectronico);

    boolean existsByCorreoElectronicoAndIdNot(String correoElectronico, Long id);
}
