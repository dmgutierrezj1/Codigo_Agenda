/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import modelo.Cita;

public class CitaDAO {

    private Connection con;

    public CitaDAO(Connection con) {
        this.con = con;
    }

 
    public boolean insertar(Cita cita) {
        String sql = "INSERT INTO cita (fecha, hora, estado, idCliente, idProfesional) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(cita.getFecha()));
            ps.setTime(2, Time.valueOf(cita.getHora()));
            ps.setString(3, cita.getEstado());
            ps.setInt(4, cita.getIdCliente());
            ps.setInt(5, cita.getIdProfesional());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar cita: " + e.getMessage());
            return false;
        }
    }

  
    public boolean actualizar(Cita cita) {
        String sql = "UPDATE cita SET fecha = ?, hora = ?, estado = ?, idCliente = ?, idProfesional = ? WHERE idCita = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(cita.getFecha()));
            ps.setTime(2, Time.valueOf(cita.getHora()));
            ps.setString(3, cita.getEstado());
            ps.setInt(4, cita.getIdCliente());
            ps.setInt(5, cita.getIdProfesional());
            ps.setInt(6, cita.getIdCita());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar cita: " + e.getMessage());
            return false;
        }
    }

 
    public boolean eliminar(int idCita) {
        String sql = "DELETE FROM cita WHERE idCita = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCita);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar cita: " + e.getMessage());
            return false;
        }
    }
    
}

    

    
