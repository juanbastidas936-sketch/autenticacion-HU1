package com.ejemplo.autenticacion.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Solicitante(
        Long id,
        String nombres,
        String apellidos,
        LocalDate fechaNacimiento,
        String direccion,
        String telefono,
        String correoElectronico,
        BigDecimal salarioBase
) {
}
