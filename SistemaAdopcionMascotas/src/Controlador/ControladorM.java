/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Mascota;
import Modelo.MascotaDAO;
import Vista.MenuPrincipal;
import Vista.VistaMascotas;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ControladorM implements ActionListener {

    private final MascotaDAO dao = new MascotaDAO();
    private final Mascota p = new Mascota();
    private final VistaMascotas vista;
    private DefaultTableModel modelo = new DefaultTableModel();

    public ControladorM(VistaMascotas v) {
        this.vista = v;
        this.vista.btnListar.addActionListener(this);
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnEditar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnBorrar.addActionListener(this);
        this.vista.btnNuevo.addActionListener(this);
        this.vista.btnMenuPrincipal.addActionListener(this); 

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
            listar (vista.tablaMascotas); 
        } else if (e.getSource() == vista.btnAgregar) {
            agregar();
            listar(vista.tablaMascotas);
            limpiarRegistro();
        } else if (e.getSource() == vista.btnEditar) {
            cargarFilaEnFormulario();
        } else if (e.getSource() == vista.btnActualizar) {
            actualizar();
            listar(vista.tablaMascotas);
            limpiarRegistro();
        } else if (e.getSource() == vista.btnBorrar) {
            eliminar();
            listar(vista.tablaMascotas);
            limpiarRegistro();
        } else if (e.getSource() == vista.btnNuevo) {
            limpiarRegistro();
        }
    }

    public void listar(JTable tablaMascotas) {
        modelo = (DefaultTableModel) tablaMascotas.getModel();
        modelo.setRowCount(0);
        List<Mascota> lista = dao.listar();
        Object[] objeto = new Object[6];
        for (int i = 0; i < lista.size(); i++) {
            objeto[0] = lista.get(i).getId();
            objeto[1] = lista.get(i).getNombre();
            objeto[2] = lista.get(i).getEspecie();
            objeto[3] = lista.get(i).getRaza();
            objeto[4] = lista.get(i).getEdad();
            objeto[5] = lista.get(i).getEstado();
            modelo.addRow(objeto);
        }
        vista.tablaMascotas.setModel(modelo);
    }

    private void cargarFilaEnFormulario() {
        int fila = vista.tablaMascotas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila.");
            return;
        }
        vista.txtId.setText(vista.tablaMascotas.getValueAt(fila, 0).toString());
        vista.txtNombre.setText(String.valueOf(vista.tablaMascotas.getValueAt(fila, 1)));
        vista.txtEspecie.setText(String.valueOf(vista.tablaMascotas.getValueAt(fila, 2)));
        vista.txtRaza.setText(String.valueOf(vista.tablaMascotas.getValueAt(fila, 3)));
        vista.txtEdad.setText(vista.tablaMascotas.getValueAt(fila, 4).toString());
        vista.txtEstado.setText(String.valueOf(vista.tablaMascotas.getValueAt(fila, 5)));
    }

   public void agregar() {
    try {
        String nombre = vista.txtNombre.getText().trim();
        String especie = vista.txtEspecie.getText().trim();
        String raza = vista.txtRaza.getText().trim();
        String edadTexto = vista.txtEdad.getText().trim();
        String estado = vista.txtEstado.getText().trim();

        if (nombre.isEmpty() || especie.isEmpty() || raza.isEmpty() || edadTexto.isEmpty() || estado.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos de la mascota.");
            return;
        }

        int edad = Integer.parseInt(edadTexto);
        if (edad < 0) {
            JOptionPane.showMessageDialog(vista, "La edad no puede ser negativa.");
            return;
        }

        p.setNombre(nombre);
        p.setEspecie(especie);
        p.setRaza(raza);
        p.setEdad(edad);
        p.setEstado(estado);

        int r = dao.agregar(p);
        if (r == 1) {
            JOptionPane.showMessageDialog(vista, "Mascota registrada con éxito.");
        } else {
            JOptionPane.showMessageDialog(vista, "Error al registrar la mascota.");
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(vista, "La edad debe ser un número entero válido.");
    }
    }

    public void actualizar() {
        if (vista.txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No se identifica el ID. Debe seleccionar la opción Editar.");
            return;
        }
        try {
            int id = Integer.parseInt(vista.txtId.getText().trim());
            String nombre = vista.txtNombre.getText().trim();
            String especie = vista.txtEspecie.getText().trim();
            String raza = vista.txtRaza.getText().trim();
            int edad = Integer.parseInt(vista.txtEdad.getText().trim());
            String estado = vista.txtEstado.getText().trim();

            p.setId(id);
            p.setNombre(nombre);
            p.setEspecie(especie);
            p.setRaza(raza);
            p.setEdad(edad);
            p.setEstado(estado);

            int r = dao.actualizar(p);
            if (r == 1) {
                JOptionPane.showMessageDialog(vista, "Mascota actualizada con éxito.");
            } else {
                JOptionPane.showMessageDialog(vista, "Error al actualizar.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Verifique que el ID y la edad sean números válidos.");
        }
    }

    public void eliminar() {
        int fila = vista.tablaMascotas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila para eliminar.");
            return;
        }
        int id = Integer.parseInt(vista.tablaMascotas.getValueAt(fila, 0).toString());
        dao.eliminar(id);
        JOptionPane.showMessageDialog(vista, "Mascota eliminada del sistema.");
    }

    void limpiarRegistro() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtEspecie.setText("");
        vista.txtRaza.setText("");
        vista.txtEdad.setText("");
        vista.txtEstado.setText("");
        vista.txtNombre.requestFocus();
    }
}