package com.example.vehiculoservice.model;
import jakarta.persistence.*;

@Entity
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private String marca;
    private double consumo;
    private double precioEnergia;

    public Vehiculo() {}

    public Vehiculo(String tipo, String marca, double consumo, double precioEnergia) {
        this.tipo = tipo;
        this.marca = marca;
        this.consumo = consumo;
        this.precioEnergia = precioEnergia;
    }

    // getters y setters
    public Long getId() { return id; }

    public String getTipo() { return tipo; }

    public String getMarca() { return marca; }

    public double getConsumo() { return consumo; }

    public double getPrecioEnergia() { return precioEnergia; }

    public void setId(Long id) { this.id = id; }

    public void setTipo(String tipo) { this.tipo = tipo; }

    public void setMarca(String marca) { this.marca = marca; }

    public void setConsumo(double consumo) { this.consumo = consumo; }

    public void setPrecioEnergia(double precioEnergia) { this.precioEnergia = precioEnergia; }
}