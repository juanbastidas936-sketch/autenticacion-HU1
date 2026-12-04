package com.ejemplo.autenticacion.adapter.in.web;

import java.time.Instant;
import java.util.List;

public record ApiError(Instant momento, int estado, String mensaje, List<String> detalles) {
}
