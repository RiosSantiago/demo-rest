package com.ucaldas.demo_rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class CursoController {

    @GetMapping("/api/curso")
    public Map<String, String> obtenerCurso(
            @RequestParam(defaultValue = "General") String nombre
    ) {
        return Map.of(
                "curso", nombre,
                "docente", "Leonardo Montes Marin",
                "semestre", "2026-1",
                "mensaje", "Bienvenido al desarrollo backend con Java"
        );
    }
}