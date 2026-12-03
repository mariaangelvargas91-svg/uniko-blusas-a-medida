package com.uniko.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.hibernate.property.access.spi.Getter;

import java.time.LocalDate;

/**
 * Entidad Pedido mapeada con Hibernate a la tabla pedido.
 * Cada pedido pertenece a un cliente (asociación muchos a uno).
 */
@Entity
@Table(name = "pedido")
public class Pedido {

    /** Identificador único del pedido (llave primaria autoincremental). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private int idPedido;

    /** Descripción de la prenda solicitada (tela, color, detalles). */
    @Column(name = "descripcion", nullable = false, length = 255)
    private String descripcion;

    /** Fecha en que se registró el pedido. */
    @Column(name = "fecha_pedido", nullable = false)
    private LocalDate fechaPedido;

    /** Fecha estimada de entrega al cliente. */
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    /** Estado del pedido: PENDIENTE, EN_PROCESO o ENTREGADO. */
    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    /** Precio acordado para el pedido. */
    @Column(name = "precio")
    private double precio;

    /** Cliente dueño del pedido (llave foránea id_cliente). */
    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(LocalDate fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}