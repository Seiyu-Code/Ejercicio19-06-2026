package com.example.vehiculoservice.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.vehiculoservice.model.Vehiculo;
import com.example.vehiculoservice.repository.VehiculoRepository;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {

    private final VehiculoRepository repo;

    public VehiculoController(VehiculoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Vehiculo> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Vehiculo crear(@RequestBody Vehiculo v) {
        return repo.save(v);
    }
}

