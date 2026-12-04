package com.ejemplo.autenticacion.adapter.in.web;

import com.ejemplo.autenticacion.domain.model.Solicitante;
import org.springframework.stereotype.Component;

@Component
public class UsuarioWebMapper {

    public Solicitante aDominio(RegistrarUsuarioRequest request) {
        return aDominio(null, request);
    }

    public Solicitante aDominio(Long id, RegistrarUsuarioRequest request) {
        return new Solicitante(id, request.nombres(), request.apellidos(), request.fechaNacimiento(),
                request.direccion(), request.telefono(), request.correoElectronico(), request.salarioBase());
    }

    public UsuarioResponse aRespuesta(Solicitante solicitante) {
        return new UsuarioResponse(solicitante.id(), solicitante.nombres(), solicitante.apellidos(),
                solicitante.fechaNacimiento(), solicitante.direccion(), solicitante.telefono(),
                solicitante.correoElectronico(), solicitante.salarioBase());
    }
}
