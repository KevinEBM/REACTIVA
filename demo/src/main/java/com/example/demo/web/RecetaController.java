package com.example.demo.web;

import com.example.demo.domain.Receta;
import com.example.demo.service.RecetaService;
import com.example.demo.web.dto.RecetaRequest;
import com.example.demo.web.dto.RecetaResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/recetas")
@Validated
public class RecetaController {

    private final RecetaService service;

    public RecetaController(RecetaService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<RecetaResponse> listar(@RequestParam(name = "dificultad", required = false) Receta.Dificultad dificultad) {
        if (dificultad != null) {
            return service.porDificultad(dificultad);
        }
        return service.listar();
    }

    @GetMapping("/{id}")
    public Mono<RecetaResponse> porId(@PathVariable Long id) {
        return service.porId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<RecetaResponse> crear(@Valid @RequestBody RecetaRequest request) {
        return service.crear(request);
    }

    @PutMapping("/{id}")
    public Mono<RecetaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody RecetaRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}

