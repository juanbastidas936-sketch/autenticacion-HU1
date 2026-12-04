package com.ejemplo.autenticacion.adapter.out.persistence;

import com.ejemplo.autenticacion.domain.model.Solicitante;
import com.ejemplo.autenticacion.domain.port.out.SolicitanteRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class SolicitantePersistenceAdapter implements SolicitanteRepository {

    private final SpringDataSolicitanteRepository jpaRepository;

    public SolicitantePersistenceAdapter(SpringDataSolicitanteRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existePorCorreoElectronico(String correoElectronico) {
        return jpaRepository.existsByCorreoElectronico(correoElectronico);
    }

    @Override
    public boolean existePorCorreoElectronicoYDistintoId(String correoElectronico, Long id) {
        return jpaRepository.existsByCorreoElectronicoAndIdNot(correoElectronico, id);
    }

    @Override
    public Solicitante guardar(Solicitante solicitante) {
        SolicitanteJpaEntity entity = solicitante.id() == null
                ? new SolicitanteJpaEntity(
                solicitante.nombres(),
                solicitante.apellidos(),
                solicitante.fechaNacimiento(),
                solicitante.direccion(),
                solicitante.telefono(),
                solicitante.correoElectronico(),
                solicitante.salarioBase())
                : jpaRepository.findById(solicitante.id())
                    .map(existente -> {
                        existente.actualizarDesde(solicitante.nombres(), solicitante.apellidos(),
                                solicitante.fechaNacimiento(), solicitante.direccion(), solicitante.telefono(),
                                solicitante.correoElectronico(), solicitante.salarioBase());
                        return existente;
                    })
                    .orElseThrow();
        return aDominio(jpaRepository.saveAndFlush(entity));
    }

    @Override
    public List<Solicitante> listar() {
        return jpaRepository.findAll().stream().map(this::aDominio).toList();
    }

    @Override
    public Optional<Solicitante> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(this::aDominio);
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }

    private Solicitante aDominio(SolicitanteJpaEntity entity) {
        return new Solicitante(entity.getId(), entity.getNombres(), entity.getApellidos(),
                entity.getFechaNacimiento(), entity.getDireccion(), entity.getTelefono(),
                entity.getCorreoElectronico(), entity.getSalarioBase());
    }
}
