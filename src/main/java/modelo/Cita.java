/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author mario
 */
public class Cita {
    
    private int idCita;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
    private int idCliente;
    private int idProfesional;
    
    public Cita() {
    }
    
    public Cita(int idCita,LocalDate fecha, LocalTime Hora, String estado, String IdCliente, String IdProfesional) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.idCliente = idCliente;
        this.idProfesional = idProfesional;
    }
    
    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }
    
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    
    public int getIdProfesional() { return idProfesional; }
    public void setIdProfesioal(int idProfesional) { this.idProfesional = idProfesional; }
    
       
}
