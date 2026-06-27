/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author mario
 */
public class DetalleCita {
    private int idDetalle;
    private int idCita;
    private int idServicio;
    private int cantidad;
    private double valor;

    public DetalleCita() {}

    public DetalleCita(int idDetalle, int idCita, int idServicio, int cantidad, double valor) {
        this.idDetalle = idDetalle;
        this.idCita = idCita;
        this.idServicio = idServicio;
        this.cantidad = cantidad;
        this.valor = valor;
        
    }

    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }
    
    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }
    
    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }
    
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    
  
    
}
