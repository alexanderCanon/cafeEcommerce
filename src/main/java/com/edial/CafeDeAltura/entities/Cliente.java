package com.edial.CafeDeAltura.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idCliente;

	@Column(name = "nombre_completo", nullable = false, length = 50)
	private String nombreCompleto;

	@Column(name = "correo_electronico", nullable = false, unique = true, length = 22)
	private String correoElectronico;

	private String telefono;

	@Column(name = "direccion_envio", nullable = false, length = 70)
	private String direccionEnvio;

	public Cliente(Integer idCliente, String nombreCompleto, String correoElectronico, String telefono, String direccionEnvio) {
		this.idCliente = idCliente;
		this.nombreCompleto = nombreCompleto;
		this.correoElectronico = correoElectronico;
		this.telefono = telefono;
		this.direccionEnvio = direccionEnvio;
	}

	public Integer getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getCorreoElectronico() {
		return correoElectronico;
	}

	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getDireccionEnvio() {
		return direccionEnvio;
	}

	public void setDireccionEnvio(String direccionEnvio) {
		this.direccionEnvio = direccionEnvio;
	}
}
