/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Controlador.ControladorLogin;
import Vista.VistaLogin;

public class Principal {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            VistaLogin login = new VistaLogin();
            new ControladorLogin(login);
            login.setLocationRelativeTo(null);
            login.setVisible(true);
        });
    }
}