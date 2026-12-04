package com.ejemplo.autenticacion.adapter.in.web;

import com.ejemplo.autenticacion.application.RegistrarSolicitanteService;
import com.ejemplo.autenticacion.domain.model.Solicitante;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final RegistrarSolicitanteService registrarSolicitante;
    private final UsuarioWebMapper mapper;

    public UsuarioController(RegistrarSolicitanteService registrarSolicitante, UsuarioWebMapper mapper) {
        this.registrarSolicitante = registrarSolicitante;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> registrar(@Valid @RequestBody RegistrarUsuarioRequest request) {
        UsuarioResponse respuesta = mapper.aRespuesta(
                registrarSolicitante.registrar(mapper.aDominio(request)));
        return ResponseEntity.created(URI.create("/api/v1/usuarios/" + respuesta.id()))
                .body(respuesta);
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return registrarSolicitante.listar().stream().map(mapper::aRespuesta).toList();
    }

    @GetMapping("/{id}")
    public UsuarioResponse obtener(@PathVariable Long id) {
        return mapper.aRespuesta(registrarSolicitante.obtener(id));
    }

    @PutMapping("/{id}")
    public UsuarioResponse actualizar(@PathVariable Long id,
                                      @Valid @RequestBody RegistrarUsuarioRequest request) {
        Solicitante actualizado = registrarSolicitante.actualizar(id, mapper.aDominio(id, request));
        return mapper.aRespuesta(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        registrarSolicitante.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
