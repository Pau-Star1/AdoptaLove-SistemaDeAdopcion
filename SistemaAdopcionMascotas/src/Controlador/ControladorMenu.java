/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Vista.MenuPrincipal;
import Vista.VistaAdoptantes;
import Vista.VistaMascotas;
import Vista.VistaSolicitudes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorMenu implements ActionListener {
 private final MenuPrincipal menu;


    public ControladorMenu(MenuPrincipal menu) {
        this.menu = menu;
        this.menu.btnMascotas.addActionListener(this);
        this.menu.btnAdoptantes.addActionListener(this);
        this.menu.btnSolicitudes.addActionListener(this);
        this.menu.btnCerrarSesion.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == menu.btnMascotas) {
            VistaMascotas v = new VistaMascotas();
            new ControladorM(v);
            v.setLocationRelativeTo(null);
            v.setVisible(true);
            menu.dispose();
        } else if (e.getSource() == menu.btnAdoptantes) {
            VistaAdoptantes v = new VistaAdoptantes();
            new ControladorA(v);
            v.setLocationRelativeTo(null);
            v.setVisible(true);
            menu.dispose();
        } else if (e.getSource() == menu.btnSolicitudes) {
            VistaSolicitudes v = new VistaSolicitudes();
            new ControladorS(v);
            v.setLocationRelativeTo(null);
            v.setVisible(true);
            menu.dispose();
        } else if (e.getSource() == menu.btnCerrarSesion) {
            System.exit(0);
        }
    }
}
