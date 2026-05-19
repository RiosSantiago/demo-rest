package com.ucaldas.demo_rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping("/api/saludo")
    public String saludar(
            @RequestParam(defaultValue = "Mundo") String nombre
    ) {
        return "Hola " + nombre + ", tu API REST funciona correctamente.";
    }
}