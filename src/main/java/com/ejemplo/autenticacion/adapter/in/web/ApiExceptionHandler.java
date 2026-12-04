package com.ejemplo.autenticacion.adapter.in.web;

import com.ejemplo.autenticacion.application.CorreoYaRegistradoException;
import com.ejemplo.autenticacion.application.UsuarioNoEncontradoException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class ApiExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> manejarValidacion(MethodArgumentNotValidException exception) {
        List<String> detalles = exception.getBindingResult().getFieldErrors().stream()
                .map(this::detalleDe)
                .toList();
        return respuesta(HttpStatus.BAD_REQUEST, "Revisa los datos enviados.", detalles);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> manejarFormatoIncorrecto(HttpMessageNotReadableException exception) {
        return respuesta(HttpStatus.BAD_REQUEST,
                "El cuerpo enviado no tiene el formato esperado (revisa, por ejemplo, fecha_nacimiento y salario_base).",
                List.of());
    }

    @ExceptionHandler({CorreoYaRegistradoException.class, DataIntegrityViolationException.class})
    public ResponseEntity<ApiError> manejarCorreoDuplicado(Exception exception) {
        return respuesta(HttpStatus.CONFLICT, "El correo electrónico ya está registrado.", List.of());
    }

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<ApiError> manejarNoEncontrado(UsuarioNoEncontradoException exception) {
        return respuesta(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> manejarErrorGeneral(Exception exception) {
        log.error("Ocurrió un error al procesar la solicitud de registro");
        return respuesta(HttpStatus.INTERNAL_SERVER_ERROR,
                "No fue posible completar el registro. Intenta nuevamente.", List.of());
    }

    private String detalleDe(FieldError error) {
        return error.getDefaultMessage() == null ? "Hay un dato inválido." : error.getDefaultMessage();
    }

    private ResponseEntity<ApiError> respuesta(HttpStatus estado, String mensaje, List<String> detalles) {
        ApiError error = new ApiError(Instant.now(), estado.value(), mensaje, detalles);
        return ResponseEntity.status(estado).body(error);
    }
}
