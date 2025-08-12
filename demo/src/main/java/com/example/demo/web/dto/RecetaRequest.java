package com.example.demo.web.dto;

import com.example.demo.domain.Receta;
import jakarta.validation.constraints.*;

public record RecetaRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 120, message = "Máximo 120 caracteres")
        String nombre,

        @Size(max = 5000, message = "Descripción muy larga")
        String descripcion,

        @NotNull(message = "El tiempo es obligatorio")
        @Positive(message = "El tiempo debe ser > 0")
        Integer tiempoMinutos,

        @NotNull(message = "La dificultad es obligatoria")
        Receta.Dificultad dificultad
) { }
