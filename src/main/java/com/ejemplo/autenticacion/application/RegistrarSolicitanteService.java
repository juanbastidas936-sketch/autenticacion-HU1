package com.ejemplo.autenticacion.application;

import com.ejemplo.autenticacion.domain.model.Solicitante;
import com.ejemplo.autenticacion.domain.port.out.SolicitanteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class RegistrarSolicitanteService {

    private static final Logger log = LoggerFactory.getLogger(RegistrarSolicitanteService.class);
    private final SolicitanteRepository solicitanteRepository;

    public RegistrarSolicitanteService(SolicitanteRepository solicitanteRepository) {
        this.solicitanteRepository = solicitanteRepository;
    }

    @Transactional
    public Solicitante registrar(Solicitante solicitante) {
        Solicitante limpio = limpiar(solicitante, null);

        log.info("Iniciando registro de solicitante");

        if (solicitanteRepository.existePorCorreoElectronico(limpio.correoElectronico())) {
            log.info("Registro rechazado porque el correo ya existe");
            throw new CorreoYaRegistradoException();
        }

        Solicitante guardado = solicitanteRepository.guardar(limpio);
        log.info("Registro de solicitante completado");
        return guardado;
    }

    @Transactional(readOnly = true)
    public List<Solicitante> listar() {
        return solicitanteRepository.listar();
    }

    @Transactional(readOnly = true)
    public Solicitante obtener(Long id) {
        return solicitanteRepository.buscarPorId(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException(id));
    }

    @Transactional
    public Solicitante actualizar(Long id, Solicitante cambios) {
        obtener(id);
        Solicitante limpio = limpiar(cambios, id);
        if (solicitanteRepository.existePorCorreoElectronicoYDistintoId(limpio.correoElectronico(), id)) {
            throw new CorreoYaRegistradoException();
        }
        return solicitanteRepository.guardar(limpio);
    }

    @Transactional
    public void eliminar(Long id) {
        obtener(id);
        solicitanteRepository.eliminar(id);
        log.info("Se eliminó el solicitante con id {}", id);
    }

    private Solicitante limpiar(Solicitante solicitante, Long id) {
        String correo = solicitante.correoElectronico().trim().toLowerCase(Locale.ROOT);
        return new Solicitante(
                id,
                solicitante.nombres().trim(),
                solicitante.apellidos().trim(),
                solicitante.fechaNacimiento(),
                solicitante.direccion() == null ? null : solicitante.direccion().trim(),
                solicitante.telefono() == null ? null : solicitante.telefono().trim(),
                correo,
                solicitante.salarioBase()
        );
    }
}
