package com.example.demo.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("recetas")
public record Receta(
        @Id
        Long id,
        String nombre,
        String descripcion,
        @Column("tiempo_minutos")
        Integer tiempoMinutos,
        Dificultad dificultad,
        @Column("creado_en")
        LocalDateTime creadoEn
) {
    public enum Dificultad { FACIL, MEDIA, DIFICIL }
}
