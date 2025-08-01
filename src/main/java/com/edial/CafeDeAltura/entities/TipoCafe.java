package com.edial.CafeDeAltura.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "tipo_cafe")
public class TipoCafe {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idTipoCafe;

	private String tipo;

	private String descripcion;

	public TipoCafe(Integer idTipoCafe, String tipo, String descripcion) {
		this.idTipoCafe = idTipoCafe;
		this.tipo = tipo;
		this.descripcion = descripcion;
	}

	public Integer getIdTipoCafe() {
		return idTipoCafe;
	}

	public void setIdTipoCafe(Integer idTipoCafe) {
		this.idTipoCafe = idTipoCafe;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
}
