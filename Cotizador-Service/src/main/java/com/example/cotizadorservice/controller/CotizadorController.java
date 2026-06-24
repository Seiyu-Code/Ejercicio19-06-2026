package com.example.cotizadorservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cotizar")
public class CotizadorController {

    @GetMapping
    public double cotizar(
            @RequestParam double distancia,
            @RequestParam double consumo,
            @RequestParam double precio
    ) {
        return distancia * consumo * precio;
    }
}