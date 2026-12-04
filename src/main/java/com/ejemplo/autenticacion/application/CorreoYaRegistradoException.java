package com.ejemplo.autenticacion.application;

public class CorreoYaRegistradoException extends RuntimeException {

    public CorreoYaRegistradoException() {
        super("El correo electrónico ya está registrado.");
    }
}
