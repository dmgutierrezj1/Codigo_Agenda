/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;

/**
 *
 * @author mario
 */
public class Servicio {
    
    private int idServicio;
    private String nombreServicio;
    private String descripcion;
    private int duracionMinutos;
    private BigDecimal precio;

    public Servicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }
    
    public Servicio() {
    }
    
    public Servicio(int idServicio, String nombreServicio, String descripcion, 
                     int duracionMinutos, BigDecimal precio) {
        this.idServicio = idServicio;
        this.nombreServicio = nombreServicio;
        this.descripcion = descripcion;
        this.duracionMinutos = duracionMinutos;
        this.precio = precio;
    }
    
    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }
    
    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }
    
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    
    @Override
    public String toString() {
        return "Servicio{id=" + idServicio + ", nombre='" + nombreServicio + "', precio=" + precio + "}";
    }
    
    
}
