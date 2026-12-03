/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Vista.MenuPrincipal;
import Vista.VistaLogin;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControladorLogin implements ActionListener {

    private final VistaLogin vista;

    public ControladorLogin(VistaLogin vista) {
        this.vista = vista;
        this.vista.btnIngresar.addActionListener(this);
        this.vista.btnSalir.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnIngresar) {
            ingresar();
        } else if (e.getSource() == vista.btnSalir) {
            System.exit(0);
        }
    }

    private void ingresar() {
        String usuario = vista.txtUsuario.getText().trim();
        String password = new String(vista.txtPassword.getPassword());

        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete el usuario y la contraseña.");
            return;
        }

        // Cambia esta validación por tu consulta a SQLite/DAO si tienes tabla de usuarios
        if (usuario.equals("admin") && password.equals("1234")) {
            JOptionPane.showMessageDialog(vista, "Bienvenido al sistema.");
            MenuPrincipal menu = new MenuPrincipal();
            new ControladorMenu(menu);
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos.");
            vista.txtPassword.setText("");
            vista.txtPassword.requestFocus();
        }
    }
}