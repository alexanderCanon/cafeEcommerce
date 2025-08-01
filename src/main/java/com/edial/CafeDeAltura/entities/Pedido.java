package com.edial.CafeDeAltura.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedido")
public class Pedido {

	@Id
	private String numOrden;

	@ManyToOne
	@JoinColumn(name = "id_cliente", nullable = false)
	private Cliente cliente;

	@Column(name = "fecha_pedido")
	private LocalDateTime fechaPedido;

	@Column(name = "estado_pedido", nullable = false)
	private String estadoPedido;

	public Pedido(String numOrden, Cliente cliente, LocalDateTime fechaPedido, String estadoPedido) {
		this.numOrden = numOrden;
		this.cliente = cliente;
		this.fechaPedido = fechaPedido;
		this.estadoPedido = estadoPedido;
	}

	public String getNumOrden() {
		return numOrden;
	}

	public void setNumOrden(String numOrden) {
		this.numOrden = numOrden;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public LocalDateTime getFechaPedido() {
		return fechaPedido;
	}

	public void setFechaPedido(LocalDateTime fechaPedido) {
		this.fechaPedido = fechaPedido;
	}

	public String getEstadoPedido() {
		return estadoPedido;
	}

	public void setEstadoPedido(String estadoPedido) {
		this.estadoPedido = estadoPedido;
	}
}