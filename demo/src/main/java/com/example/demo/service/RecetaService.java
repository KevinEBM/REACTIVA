package com.example.demo.service;

import com.example.demo.domain.Receta;
import com.example.demo.repository.RecetaRepository;
import com.example.demo.web.dto.RecetaRequest;
import com.example.demo.web.dto.RecetaResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class RecetaService {

    private final RecetaRepository repo;

    public RecetaService(RecetaRepository repo) {
        this.repo = repo;
    }

    private RecetaResponse toResponse(Receta r) {
        return new RecetaResponse(
                r.id(), r.nombre(), r.descripcion(),
                r.tiempoMinutos(), r.dificultad(), r.creadoEn()
        );
    }

    private Receta fromCreate(Long id, RecetaRequest req, LocalDateTime creado) {
        return new Receta(
                id,
                req.nombre(),
                req.descripcion(),
                req.tiempoMinutos(),
                req.dificultad(),
                creado
        );
    }

    public Flux<RecetaResponse> listar() {
        return repo.findAll().map(this::toResponse);
    }

    public Mono<RecetaResponse> porId(Long id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Receta no encontrada")))
                .map(this::toResponse);
    }

    public Flux<RecetaResponse> porDificultad(Receta.Dificultad dif) {
        return repo.findByDificultad(dif).map(this::toResponse);
    }

    public Mono<RecetaResponse> crear(RecetaRequest req) {
        Receta nuevo = fromCreate(null, req, LocalDateTime.now());
        return repo.save(nuevo).map(this::toResponse);
    }

    public Mono<RecetaResponse> actualizar(Long id, RecetaRequest req) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Receta no encontrada")))
                .flatMap(actual -> {
                    Receta actualizado = new Receta(
                            actual.id(),
                            req.nombre(),
                            req.descripcion(),
                            req.tiempoMinutos(),
                            req.dificultad(),
                            actual.creadoEn()
                    );
                    return repo.save(actualizado);
                })
                .map(this::toResponse);
    }

    public Mono<Void> eliminar(Long id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Receta no encontrada")))
                .flatMap(r -> repo.deleteById(r.id()));
    }
}

