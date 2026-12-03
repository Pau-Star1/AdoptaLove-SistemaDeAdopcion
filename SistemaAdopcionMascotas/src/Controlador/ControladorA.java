/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Adoptante;
import Modelo.AdoptanteDAO;
import Vista.MenuPrincipal;
import Vista.VistaAdoptantes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ControladorA implements ActionListener {

    private final AdoptanteDAO dao = new AdoptanteDAO();
    private final Adoptante a = new Adoptante();
    private final VistaAdoptantes vista;
    private DefaultTableModel modelo = new DefaultTableModel();

    public ControladorA(VistaAdoptantes v) {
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
            listar(vista.tablaAdoptantes);
        } else if (e.getSource() == vista.btnAgregar) {
            if (agregar()) {
                listar(vista.tablaAdoptantes);
                limpiarRegistro();
            }
        } else if (e.getSource() == vista.btnEditar) {
            cargarFilaEnFormulario();
        } else if (e.getSource() == vista.btnActualizar) {
            if (actualizar()) {
                listar(vista.tablaAdoptantes);
                limpiarRegistro();
            }
        } else if (e.getSource() == vista.btnBorrar) {
            if (eliminar()) {
                listar(vista.tablaAdoptantes);
                limpiarRegistro();
            }
        } else if (e.getSource() == vista.btnNuevo) {
            limpiarRegistro();
        }
    }

    public void listar(JTable tablaAdoptantes) {
        modelo = (DefaultTableModel) tablaAdoptantes.getModel();
        modelo.setRowCount(0);
        List<Adoptante> lista = dao.listar();

        Object[] objeto = new Object[6];
        for (int i = 0; i < lista.size(); i++) {
            objeto[0] = lista.get(i).getId();
            objeto[1] = lista.get(i).getCedula();
            objeto[2] = lista.get(i).getNombre();
            objeto[3] = lista.get(i).getTelefono();
            objeto[4] = lista.get(i).getCorreo();
            objeto[5] = lista.get(i).getDireccion();
            modelo.addRow(objeto);
        }
        vista.tablaAdoptantes.setModel(modelo);
    }

    private void cargarFilaEnFormulario() {
        int fila = vista.tablaAdoptantes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila.");
            return;
        }
        vista.txtId.setText(String.valueOf(vista.tablaAdoptantes.getValueAt(fila, 0)));
        vista.txtCedula.setText(String.valueOf(vista.tablaAdoptantes.getValueAt(fila, 1)));
        vista.txtNombre.setText(String.valueOf(vista.tablaAdoptantes.getValueAt(fila, 2)));
        vista.txtTelefono.setText(String.valueOf(vista.tablaAdoptantes.getValueAt(fila, 3)));
        vista.txtCorreo.setText(String.valueOf(vista.tablaAdoptantes.getValueAt(fila, 4)));
        vista.txtDireccion.setText(String.valueOf(vista.tablaAdoptantes.getValueAt(fila, 5)));
    }

    public boolean agregar() {
        String cedula = vista.txtCedula.getText().trim();
        String nombre = vista.txtNombre.getText().trim();
        String telefono = vista.txtTelefono.getText().trim();
        String correo = vista.txtCorreo.getText().trim();
        String direccion = vista.txtDireccion.getText().trim();

        if (cedula.isEmpty() || nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty() || direccion.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos del adoptante.");
            return false;
        }

        a.setCedula(cedula);
        a.setNombre(nombre);
        a.setTelefono(telefono);
        a.setCorreo(correo);
        a.setDireccion(direccion);

        boolean r = dao.agregar(a);
        if (r) {
            JOptionPane.showMessageDialog(vista, "Adoptante registrado con éxito.");
            return true;
        } else {
            JOptionPane.showMessageDialog(vista, "Error al registrar el adoptante.");
            return false;
        }
    }

    public boolean actualizar() {
        String idTexto = vista.txtId.getText().trim();
        String cedula = vista.txtCedula.getText().trim();
        String nombre = vista.txtNombre.getText().trim();
        String telefono = vista.txtTelefono.getText().trim();
        String correo = vista.txtCorreo.getText().trim();
        String direccion = vista.txtDireccion.getText().trim();

        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No se identifica el ID. Debe seleccionar la opción Editar.");
            return false;
        }

        if (cedula.isEmpty() || nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty() || direccion.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos del adoptante.");
            return false;
        }

        try {
            int id = Integer.parseInt(idTexto);
            if (id <= 0) {
                JOptionPane.showMessageDialog(vista, "El ID debe ser un número entero mayor que cero.");
                return false;
            }

            a.setId(id);
            a.setCedula(cedula);
            a.setNombre(nombre);
            a.setTelefono(telefono);
            a.setCorreo(correo);
            a.setDireccion(direccion);

            boolean r = dao.actualizar(a);
            if (r) {
                JOptionPane.showMessageDialog(vista, "Adoptante actualizado con éxito.");
                return true;
            } else {
                JOptionPane.showMessageDialog(vista, "Error al actualizar el adoptante.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "El ID debe ser un número válido.");
            return false;
        }
    }

    public boolean eliminar() {
        int fila = vista.tablaAdoptantes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila para eliminar.");
            return false;
        }
        int id = Integer.parseInt(vista.tablaAdoptantes.getValueAt(fila, 0).toString());
        boolean r = dao.eliminar(id);
        if (r) {
            JOptionPane.showMessageDialog(vista, "Adoptante eliminado del sistema.");
            return true;
        } else {
            JOptionPane.showMessageDialog(vista, "Error al eliminar el adoptante.");
            return false;
        }
    }

    void limpiarRegistro() {
        vista.txtId.setText("");
        vista.txtCedula.setText("");
        vista.txtNombre.setText("");
        vista.txtTelefono.setText("");
        vista.txtCorreo.setText("");
        vista.txtDireccion.setText("");
        vista.txtCedula.requestFocus();
    }
}