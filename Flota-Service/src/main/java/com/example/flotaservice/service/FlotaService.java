package com.example.flotaservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FlotaService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String procesar() {

        // 🔹 1. Llamar a Vehiculo-Service
        String urlVehiculos = "http://localhost:8081/vehiculos";

        Object[] vehiculos = restTemplate.getForObject(urlVehiculos, Object[].class);

        // 🔹 2. Llamar a Cotizador-Service
        String urlCotizador = "http://localhost:8082/cotizar?distancia=100&consumo=0.02&precio=15500";

        Double costo = restTemplate.getForObject(urlCotizador, Double.class);

        return "Vehiculos encontrados: " + vehiculos.length +
                " | Costo ejemplo: $" + costo;
    }
}