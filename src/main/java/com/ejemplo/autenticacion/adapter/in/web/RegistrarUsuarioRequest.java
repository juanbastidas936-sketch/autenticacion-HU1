package com.ejemplo.autenticacion.adapter.in.web;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RegistrarUsuarioRequest(
        @NotBlank(message = "nombres es obligatorio")
        String nombres,

        @NotBlank(message = "apellidos es obligatorio")
        String apellidos,

        @JsonProperty("fecha_nacimiento")
        LocalDate fechaNacimiento,

        String direccion,

        String telefono,

        @JsonProperty("correo_electronico")
        @NotBlank(message = "correo_electronico es obligatorio")
        @Email(message = "correo_electronico debe tener un formato válido")
        String correoElectronico,

        @JsonProperty("salario_base")
        @NotNull(message = "salario_base es obligatorio")
        @DecimalMin(value = "0", message = "salario_base debe ser mayor o igual a 0")
        @DecimalMax(value = "15000000", message = "salario_base debe ser menor o igual a 15000000")
        BigDecimal salarioBase
) {
}
