/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.codigoagenda;

import controlador.ClienteControlador;
import modelo.dao.ClienteDAO;
import utilidades.Conexion;
import vista.FrmCodigoAgenda;

/**
 *
 * @author mario
 */
public class CodigoAgenda {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        FrmCodigoAgenda frmCodigoAgenda = new FrmCodigoAgenda();
        ClienteDAO clienteDAO = new ClienteDAO();
        
        ClienteControlador controlador = new ClienteControlador (frmCodigoAgenda, clienteDAO);
        
        frmCodigoAgenda.setVisible(true);
          
    }
}
