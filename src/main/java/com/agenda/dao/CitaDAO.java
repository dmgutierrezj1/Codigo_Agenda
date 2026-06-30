/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.agenda.dao;

import com.agenda.model.Cita;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CitaDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/codigo_agenda?useSSL=false&serverTimezone=UTC";
    private String jdbcUsername = "root";
    private String jdbcPassword = "Marcela1986$"; 

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public boolean insertarCita(Cita cita) throws SQLException {
        String sql = "INSERT INTO cita (fecha, hora, estado, id_cliente, id_profesional) VALUES (?, ?, ?, ?, ?)";
        boolean filaInsertada = false;
        
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setDate(1, cita.getFecha());
            statement.setTime(2, cita.getHora());
            statement.setString(3, cita.getEstado());
            statement.setInt(4, cita.getIdCliente());
            statement.setInt(5, cita.getIdProfesional());
            
            filaInsertada = statement.executeUpdate() > 0;
        }
        return filaInsertada;
    }
}
        

    
   
    

