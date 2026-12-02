package com.uniko.modelo;

/**
 * Entidad Cliente con sus medidas corporales para blusas a medida.
 */
public class Cliente {

    private int idCliente;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private double busto;
    private double cintura;
    private double cadera;
    private double largoBlusa;
    private double anchoHombro;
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
