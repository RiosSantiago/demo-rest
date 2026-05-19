package com.ucaldas.demo_rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class EstadoController {

    @GetMapping("/api/estado")
    public Map<String, Object> obtenerEstado() {
        return Map.of(
                "estado", "OK",
                "mensaje", "API REST funcionando",
                "version", "1.0.0",
                "fecha", LocalDateTime.now().toString()
        );
    }
}