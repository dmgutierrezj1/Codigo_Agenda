/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.swing.JOptionPane;
import modelo.Cliente;
import modelo.dao.ClienteDAO;
import vista.FrmCodigoAgenda;

/**
 *
 * @author mario
 */
public class ClienteControlador {
    private ClienteDAO clienteDAO;
    private FrmCodigoAgenda vista;
    
    public ClienteControlador(FrmCodigoAgenda vista, ClienteDAO clienteDAO){
        this.vista = vista;
        this.clienteDAO = clienteDAO;
        
        this.vista.getBtnRegistro().addActionListener(e -> registrarCliente ());
    }
    
    public void registrarCliente (){
        
        int id_cliente = Integer.parseInt(vista.getTxtId_cliente().getText().trim());
        String nombre = vista.getTxtNombre().getText().trim();
        String apellido = vista.getTxtApellido().getText().trim();
        String telefono = vista.getTxtTelefono().getText().trim();
        String correo = vista.getTxtCorreo().getText().trim();
        String direccion = vista.getTxtDireccion().getText().trim();
        
        
        if(nombre.isEmpty() || correo.isEmpty()){
            JOptionPane.showMessageDialog(vista, "Todos los campos son obligatorios");
            return;
        }
        
       Cliente cliente = new Cliente (id_cliente, nombre, apellido, telefono, correo, direccion);
       clienteDAO.registrarCliente(cliente);
       JOptionPane.showMessageDialog(vista, "Cliente Registrado Exitosamente");   
    }
    
    
}
