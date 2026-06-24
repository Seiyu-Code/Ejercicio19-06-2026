package com.example.vehiculoservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.vehiculoservice.model.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
}