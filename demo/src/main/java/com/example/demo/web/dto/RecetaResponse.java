package com.example.demo.web.dto;

import com.example.demo.domain.Receta;

import java.time.LocalDateTime;

public record RecetaResponse(
        Long id,
        String nombre,
        String descripcion,
        Integer tiempoMinutos,
        Receta.Dificultad dificultad,
        LocalDateTime creadoEn
) { }
