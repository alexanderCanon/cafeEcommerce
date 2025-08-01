package com.edial.CafeDeAltura.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria")
public class Categoria {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idCategoria;

	private String tueste;

	private Boolean edicionLimitada;

	private Boolean especial;

	public Categoria(Integer idCategoria, String tueste, Boolean edicionLimitada, Boolean especial) {
		this.idCategoria = idCategoria;
		this.tueste = tueste;
		this.edicionLimitada = edicionLimitada;
		this.especial = especial;
	}

	public Integer getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(Integer idCategoria) {
		this.idCategoria = idCategoria;
	}

	public String getTueste() {
		return tueste;
	}

	public void setTueste(String tueste) {
		this.tueste = tueste;
	}

	public Boolean getEdicionLimitada() {
		return edicionLimitada;
	}

	public void setEdicionLimitada(Boolean edicionLimitada) {
		this.edicionLimitada = edicionLimitada;
	}

	public Boolean getEspecial() {
		return especial;
	}

	public void setEspecial(Boolean especial) {
		this.especial = especial;
	}
}
