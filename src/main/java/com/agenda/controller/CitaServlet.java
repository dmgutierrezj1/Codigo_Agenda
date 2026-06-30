/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.agenda.controller;

import com.agenda.dao.CitaDAO;
import com.agenda.model.Cita;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author mario
 */
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.sql.SQLException;

@WebServlet("/cita")
public class CitaServlet extends HttpServlet {
    private CitaDAO citaDAO;
    
    @Override
    public void init() {
        citaDAO = new CitaDAO();
    }
 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("registrar-cita.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            String fechaCapturada = request.getParameter("fecha");
            String horaCapturada = request.getParameter("hora");
            String estadoCapturado = request.getParameter("estado");
            int idClienteCapturado = Integer.parseInt(request.getParameter("idCliente"));
            int idProfesionalCapturado = Integer.parseInt(request.getParameter("idProfesional"));

            Date fecha = Date.valueOf(fechaCapturada);
            Time hora = Time.valueOf(horaCapturada + ":00"); // Se añaden segundos para el formato HH:mm:ss

            Cita nuevaCita = new Cita(fecha, hora, estadoCapturado, idClienteCapturado, idProfesionalCapturado);

            boolean exito = citaDAO.insertarCita(nuevaCita);

            if (exito) {
                request.setAttribute("mensaje", "¡Cita agendada con éxito en el sistema!");
            } else {
                request.setAttribute("mensaje", "No se pudo registrar la cita. Verifica la información.");
            }
            
        } catch (IllegalArgumentException | SQLException e) {
            request.setAttribute("mensaje", "Error técnico en el servidor: " + e.getMessage());
        }

        request.getRequestDispatcher("registrar-cita.jsp").forward(request, response);
    }
    
}
