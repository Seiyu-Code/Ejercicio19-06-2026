package com.example.flotaservice.controller;

import org.springframework.web.bind.annotation.*;

import com.example.flotaservice.service.FlotaService;

@RestController
@RequestMapping("/flota")
public class FlotaController {

    private final FlotaService service;

    public FlotaController(FlotaService service) {
        this.service = service;
    }

    @GetMapping
    public String ejecutar() {
        return service.procesar();
    }
}