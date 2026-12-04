package com.ejemplo.autenticacion.application;

public class UsuarioNoEncontradoException extends RuntimeException {

    public UsuarioNoEncontradoException(Long id) {
        super("No se encontró un usuario con el número " + id + ".");
    }
}
