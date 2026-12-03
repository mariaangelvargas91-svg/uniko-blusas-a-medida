package com.uniko.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad Cliente mapeada con Hibernate a la tabla cliente.
 * Incluye las medidas corporales para confeccionar blusas a medida.
 */
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private int idCliente;

    @Column(name = "nombre", nullable = false, length = 60)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 60)
    private String apellido;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "correo", length = 80)
    private String correo;

    @Column(name = "busto")
    private double busto;

    @Column(name = "cintura")
    private double cintura;

    @Column(name = "cadera")
    private double cadera;

    @Column(name = "largo_blusa")
    private double largoBlusa;

    @Column(name = "ancho_hombro")
    private double anchoHombro;

    @Column(name = "largo_manga")
    private double largoManga;

    public Cliente() { }

    public Cliente(String nombre, String apellido, String telefono, String correo,
                   double busto, double cintura, double cadera,
                   double largoBlusa, double anchoHombro, double largoManga) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.busto = busto;
        this.cintura = cintura;
        this.cadera = cadera;
        this.largoBlusa = largoBlusa;
        this.anchoHombro = anchoHombro;
        this.largoManga = largoManga;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public double getBusto() { return busto; }
    public void setBusto(double busto) { this.busto = busto; }
    public double getCintura() { return cintura; }
    public void setCintura(double cintura) { this.cintura = cintura; }
    public double getCadera() { return cadera; }
    public void setCadera(double cadera) { this.cadera = cadera; }
    public double getLargoBlusa() { return largoBlusa; }
    public void setLargoBlusa(double largoBlusa) { this.largoBlusa = largoBlusa; }
    public double getAnchoHombro() { return anchoHombro; }
    public void setAnchoHombro(double anchoHombro) { this.anchoHombro = anchoHombro; }
    public double getLargoManga() { return largoManga; }
    public void setLargoManga(double largoManga) { this.largoManga = largoManga; }
}
