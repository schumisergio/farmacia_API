package com.sergio.farmacia.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Medicamento {

    @Id
    private Long id;

    private String nombreMedicamento;
    private String droga;
    private double precio;
    private int stock;

    public Medicamento() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreMedicamento() { return nombreMedicamento; }
    public void setNombreMedicamento(String nombreMedicamento) { this.nombreMedicamento = nombreMedicamento; }

    public String getDroga() { return droga; }
    public void setDroga(String droga) { this.droga = droga; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}