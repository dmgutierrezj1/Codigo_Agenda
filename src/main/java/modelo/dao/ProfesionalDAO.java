/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import modelo.Profesional;
import utilidades.Conexion;

/**
 *
 * @author mario
 */
public class ProfesionalDAO {

    // 1. INSERCION (Create)
    public boolean insertar(Profesional profesional) {
        String sql = "INSERT INTO profesional (nombre, apellido, especialidad, telefono, correoElectronico) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return false;
            
            ps.setString(1, profesional.getNombre());
            ps.setString(2, profesional.getApellido());
            ps.setString(3, profesional.getEspecialidad());
            ps.setString(4, profesional.getTelefono());
            ps.setString(5, profesional.getCorreo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar profesional: " + e.getMessage());
            return false;
        }
    }

    // 2. ACTUALIZACION (Update)
    public boolean actualizar(Profesional profesional) {
        String sql = "UPDATE profesional SET nombre = ?, apellido = ?, especialidad = ?, telefono = ?, correo = ? WHERE id_profesional = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return false;
            
            ps.setString(1, profesional.getNombre());
            ps.setString(2, profesional.getApellido());
            ps.setString(3, profesional.getEspecialidad());
            ps.setString(4, profesional.getTelefono());
            ps.setString(5, profesional.getCorreo());
            ps.setInt(6, profesional.getIdProfesional());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar profesional: " + e.getMessage());
            return false;
        }
    }

    // 3. ELIMINACION (Delete)
    public boolean eliminar(int idProfesional) {
        String sql = "DELETE FROM profesional WHERE id_profesional = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return false;
            
            ps.setInt(1, idProfesional);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar profesional: " + e.getMessage());
            return false;
        }
    }
}   
    

