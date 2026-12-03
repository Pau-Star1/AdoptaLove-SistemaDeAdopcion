/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Solicitud;
import Modelo.SolicitudDAO;
import Vista.MenuPrincipal;
import Vista.VistaSolicitudes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ControladorS implements ActionListener {

    private final SolicitudDAO dao = new SolicitudDAO();
    private final Solicitud s = new Solicitud();
    private final VistaSolicitudes vista;
    private DefaultTableModel modelo = new DefaultTableModel();

    public ControladorS(VistaSolicitudes v) {
        this.vista = v;
        this.vista.btnMenuPrincipal.addActionListener(this);
        this.vista.btnListar.addActionListener(this);
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnEditar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnBorrar.addActionListener(this);
        this.vista.btnNuevo.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnMenuPrincipal) {
            MenuPrincipal menu = new MenuPrincipal();
            new ControladorMenu(menu);
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
            vista.dispose();
        } else if (e.getSource() == vista.btnListar) {
            listar(vista.tablaSolicitudes);
        } else if (e.getSource() == vista.btnAgregar) {
            if (agregar()) {
                listar(vista.tablaSolicitudes);
                limpiarRegistro();
            }
        } else if (e.getSource() == vista.btnEditar) {
            cargarFilaEnFormulario();
        } else if (e.getSource() == vista.btnActualizar) {
            if (actualizar()) {
                listar(vista.tablaSolicitudes);
                limpiarRegistro();
            }
        } else if (e.getSource() == vista.btnBorrar) {
            if (eliminar()) {
                listar(vista.tablaSolicitudes);
                limpiarRegistro();
            }
        } else if (e.getSource() == vista.btnNuevo) {
            limpiarRegistro();
        }
    }

    public void listar(JTable tablaSolicitudes) {
        modelo = (DefaultTableModel) tablaSolicitudes.getModel();
        modelo.setRowCount(0);
        List<Solicitud> lista = dao.listar();

        Object[] objeto = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            objeto[0] = lista.get(i).getId();
            objeto[1] = lista.get(i).getIdMascotas();
            objeto[2] = lista.get(i).getIdAdoptantes();
            objeto[3] = lista.get(i).getFecha();
            objeto[4] = lista.get(i).getEstadoSolicitud();
            modelo.addRow(objeto);
        }
        vista.tablaSolicitudes.setModel(modelo);
    }

    private void cargarFilaEnFormulario() {
        int fila = vista.tablaSolicitudes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila.");
            return;
        }
        vista.txtId.setText(String.valueOf(vista.tablaSolicitudes.getValueAt(fila, 0)));
        vista.txtIdMascota.setText(String.valueOf(vista.tablaSolicitudes.getValueAt(fila, 1)));
        vista.txtIdAdoptante.setText(String.valueOf(vista.tablaSolicitudes.getValueAt(fila, 2)));
        vista.txtFecha.setText(String.valueOf(vista.tablaSolicitudes.getValueAt(fila, 3)));
        vista.txtEstadoSolicitud.setText(String.valueOf(vista.tablaSolicitudes.getValueAt(fila, 4)));
    }

    public boolean agregar() {
        String idMascotaTexto = vista.txtIdMascota.getText().trim();
        String idAdoptanteTexto = vista.txtIdAdoptante.getText().trim();
        String fecha = vista.txtFecha.getText().trim();
        String estado = vista.txtEstadoSolicitud.getText().trim();

        if (idMascotaTexto.isEmpty() || idAdoptanteTexto.isEmpty() || fecha.isEmpty() || estado.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos de la solicitud.");
            return false;
        }

        try {
            int idMascota = Integer.parseInt(idMascotaTexto);
            int idAdoptante = Integer.parseInt(idAdoptanteTexto);

            if (idMascota <= 0 || idAdoptante <= 0) {
                JOptionPane.showMessageDialog(vista, "Los IDs de mascota y adoptante deben ser mayores que cero.");
                return false;
            }

            s.setIdMascotas(idMascota);
            s.setIdAdoptantes(idAdoptante);
            s.setFecha(fecha);
            s.setEstadoSolicitud(estado);

            boolean r = dao.agregar(s);
            if (r) {
                JOptionPane.showMessageDialog(vista, "Solicitud registrada con éxito.");
                return true;
            } else {
                JOptionPane.showMessageDialog(vista, "Error al registrar la solicitud.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "El ID de mascota y el ID de adoptante deben ser números enteros.");
            return false;
        }
    }

    public boolean actualizar() {
        String idTexto = vista.txtId.getText().trim();
        String idMascotaTexto = vista.txtIdMascota.getText().trim();
        String idAdoptanteTexto = vista.txtIdAdoptante.getText().trim();
        String fecha = vista.txtFecha.getText().trim();
        String estado = vista.txtEstadoSolicitud.getText().trim();

        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No se identifica el ID. Debe seleccionar la opción Editar.");
            return false;
        }

        if (idMascotaTexto.isEmpty() || idAdoptanteTexto.isEmpty() || fecha.isEmpty() || estado.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos de la solicitud.");
            return false;
        }

        try {
            int id = Integer.parseInt(idTexto);
            int idMascota = Integer.parseInt(idMascotaTexto);
            int idAdoptante = Integer.parseInt(idAdoptanteTexto);

            if (id <= 0 || idMascota <= 0 || idAdoptante <= 0) {
                JOptionPane.showMessageDialog(vista, "Los IDs deben ser números enteros mayores que cero.");
                return false;
            }

            s.setId(id);
            s.setIdMascotas(idMascota);
            s.setIdAdoptantes(idAdoptante);
            s.setFecha(fecha);
            s.setEstadoSolicitud(estado);

            boolean r = dao.actualizar(s);
            if (r) {
                JOptionPane.showMessageDialog(vista, "Solicitud actualizada con éxito.");
                return true;
            } else {
                JOptionPane.showMessageDialog(vista, "Error al actualizar la solicitud.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Verifique que los IDs sean números enteros válidos.");
            return false;
        }
    }

    public boolean eliminar() {
        int fila = vista.tablaSolicitudes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila para eliminar.");
            return false;
        }
        int id = Integer.parseInt(vista.tablaSolicitudes.getValueAt(fila, 0).toString());
        boolean r = dao.eliminar(id);
        if (r) {
            JOptionPane.showMessageDialog(vista, "Solicitud eliminada del sistema.");
            return true;
        } else {
            JOptionPane.showMessageDialog(vista, "Error al eliminar la solicitud.");
            return false;
        }
    }

    void limpiarRegistro() {
        vista.txtId.setText("");
        vista.txtIdMascota.setText("");
        vista.txtIdAdoptante.setText("");
        vista.txtFecha.setText("");
        vista.txtEstadoSolicitud.setText("");
        vista.txtIdMascota.requestFocus();
    }
}