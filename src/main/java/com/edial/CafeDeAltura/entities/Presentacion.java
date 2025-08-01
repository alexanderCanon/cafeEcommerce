package com.edial.CafeDeAltura.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "presentacion")
public class Presentacion {

	@Id
	private String sku;

	private String descripcion;

	private Integer peso;

	@Column(nullable = false, precision = 10, scale = 2)
	private java.math.BigDecimal precio;

	private Integer cantidad;

	public Presentacion(String sku, String descripcion, Integer peso, BigDecimal precio, Integer cantidad) {
		this.sku = sku;
		this.descripcion = descripcion;
		this.peso = peso;
		this.precio = precio;
		this.cantidad = cantidad;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getPeso() {
		return peso;
	}

	public void setPeso(Integer peso) {
		this.peso = peso;
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
}
