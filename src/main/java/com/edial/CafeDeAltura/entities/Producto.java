package com.edial.CafeDeAltura.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "producto")
public class Producto {

	@Id
	private String idProducto;

	@ManyToOne
	@JoinColumn(name = "id_tipo_cafe", nullable = false)
	private TipoCafe tipoCafe;

	@ManyToOne
	@JoinColumn(name = "id_categoria", nullable = false)
	private Categoria categoria;

	@ManyToOne
	@JoinColumn(name = "sku_presentacion", nullable = false)
	private Presentacion presentacion;

	private String descripcion;

	public Producto(String idProducto, TipoCafe tipoCafe, Categoria categoria, Presentacion presentacion, String descripcion) {
		this.idProducto = idProducto;
		this.tipoCafe = tipoCafe;
		this.categoria = categoria;
		this.presentacion = presentacion;
		this.descripcion = descripcion;
	}

	public String getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(String idProducto) {
		this.idProducto = idProducto;
	}

	public TipoCafe getTipoCafe() {
		return tipoCafe;
	}

	public void setTipoCafe(TipoCafe tipoCafe) {
		this.tipoCafe = tipoCafe;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Presentacion getPresentacion() {
		return presentacion;
	}

	public void setPresentacion(Presentacion presentacion) {
		this.presentacion = presentacion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
}
