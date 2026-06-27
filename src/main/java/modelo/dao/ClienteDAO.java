/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Cliente;
import utilidades.Conexion;

/**
 *
 * @author mario
 */
public class ClienteDAO {
   
    // 1. INSERCION (Create)
    public boolean registrarCliente(Cliente cliente) {
        String sql = "INSERT INTO cliente (nombre, apellido, telefono, correo, direccion) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)){
                
            if (con == null) return false; 
            
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());           
            ps.setString(5, cliente.getDireccion());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar cliente: " + e.getMessage());
            return false;
        }
    }

    // 2. CONSULTA POR ID
    public cliente consultarPorId(int id_cliente) {
        String sql = "SELECT * FROM cliente WHERE id_cliente = ?";
        
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return null;
            
            ps.setInt(1, id_cliente);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new cliente (                       
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("apellido"), 
                        rs.getString("telefono"),
                        rs.getString("correo"),                    
                        rs.getString("direccion")             
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar cliente por ID: " + e.getMessage());
        }
        return null;
    }

    // 3. ACTUALIZACION (Update)
    public boolean actualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre = ?, apellido = ?, telefono = ?, correo = ?, direccion = ? WHERE id_cliente = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return false;
       
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());           
            ps.setString(5, cliente.getDireccion());
            ps.setInt(6, cliente.getId_cliente());            
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    // 4. ELIMINACION (Delete)
    public boolean eliminar(int id_cliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con == null) return false;
            
            ps.setInt(1, id_cliente);
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }   
    
}