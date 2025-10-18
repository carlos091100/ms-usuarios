package com.srs.proyecto.tienda.entidades;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Producto {
    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private BigDecimal precio;

    @ManyToOne
    private Categoria categoria;

    // Getters y Setters
    public Long getId() { 
    	return id; }
    public void setId(Long id) { 
    	this.id = id; }
    public String getNombre() { 
    	return nombre; }
    public void setNombre(String nombre) { 
    	this.nombre = nombre; }
    public BigDecimal getPrecio() { 
    	return precio; }
    public void setPrecio(BigDecimal precio) { 
    	this.precio = precio; }
    public Categoria getCategoria() { 
    	return categoria; }
    public void setCategoria(Categoria categoria) { 
    	this.categoria = categoria; }
}