package com.example.demo.repository;

import com.example.demo.domain.Receta;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface RecetaRepository extends ReactiveCrudRepository<Receta, Long> {
    Flux<Receta> findByDificultad(Receta.Dificultad dificultad);
}
