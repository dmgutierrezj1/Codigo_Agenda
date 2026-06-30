<%-- 
    Document   : registrar-cita
    Created on : 29/06/2026, 10:23:20 p. m.
    Author     : mario
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agendamiento de Citas - Código Agenda</title>
        <style>
            body { font-family: Arial, sans-serif; background-color: #f4f7f6; margin: 40px; }
            .container { max-width: 500px; background: white; padding: 25px; border-radius: 8px; box-shadow: 0px 0px 10px rgba(0,0,0,0.1); margin: 0 auto; }
            h2 { text-align: center; color: #333; }
            .form-group { margin-bottom: 15px; }
            label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
            input[type="text"], input[type="date"], input[type="time"], select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
            button { width: 100%; padding: 10px; background-color: #28a745; color: white; border: none; border-radius: 4px; font-size: 16px; cursor: pointer; }
            button:hover { background-color: #218838; }
            .alert { padding: 10px; margin-bottom: 15px; border-radius: 4px; text-align: center; font-weight: bold; }
            .alert-info { background-color: #d1ecf1; color: #0c5460; border: 1px solid #bee5eb; }
        </style>
    </head>
    <body>

        <div class="container">
            <h2>Agendar Nueva Cita</h2>

            <% 
                String mensaje = (String) request.getAttribute("mensaje");
                if (mensaje != null) {
            %>
                <div class="alert alert-info">
                    <%= mensaje %>
                </div>
            <% 
                } 
            %>

            <form action="cita" method="POST">
                
                <div class="form-group">
                    <label for="fecha">Fecha de la Cita:</label>
                    <input type="date" id="fecha" name="fecha" required>
                </div>

                <div class="form-group">
                    <label for="hora">Hora de la Cita:</label>
                    <input type="time" id="hora" name="hora" required>
                </div>

                <div class="form-group">
                    <label for="estado">Estado Inicial:</label>
                    <select id="estado" name="estado" required>
                        <option value="Asignada">Asignada</option>
                        <option value="Pendiente">Pendiente</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="idCliente">ID del Cliente (Número):</label>
                    <input type="text" id="idCliente" name="idCliente" placeholder="Ej. 1" required>
                </div>

                <div class="form-group">
                    <label for="idProfesional">ID del Profesional (Número):</label>
                    <input type="text" id="idProfesional" name="idProfesional" placeholder="Ej. 2" required>
                </div>

                <button type="submit">Confirmar Agendamiento</button>
            </form>
        </div>

    </body>
</html>
