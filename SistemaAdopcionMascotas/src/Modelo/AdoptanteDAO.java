/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdoptanteDAO {

    private final Conexion conexion = new Conexion();

    public List<Adoptante> listar() {
        List<Adoptante> lista = new ArrayList<>();
        String sql = "SELECT * FROM adoptantes";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Adoptante a = new Adoptante();
                a.setId(rs.getInt("id"));
                a.setCedula(rs.getString("cedula"));
                a.setNombre(rs.getString("nombre"));
                a.setTelefono(rs.getString("telefono"));
                a.setCorreo(rs.getString("correo"));
                a.setDireccion(rs.getString("direccion"));
                lista.add(a);
            }
        } catch (Exception e) {
            System.out.println("Error al listar adoptantes: " + e.getMessage());
        } finally {
            cerrarRecursos(rs, ps, con);
        }
        return lista;
    }

    public boolean agregar(Adoptante a) {
        String sql = "INSERT INTO adoptantes(cedula, nombre, telefono, correo, direccion) VALUES(?, ?, ?, ?, ?)";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, a.getCedula());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getTelefono());
            ps.setString(4, a.getCorreo());
            ps.setString(5, a.getDireccion());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar adoptante: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(null, ps, con);
        }
    }

    public boolean actualizar(Adoptante a) {
        String sql = "UPDATE adoptantes SET cedula=?, nombre=?, telefono=?, correo=?, direccion=? WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, a.getCedula());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getTelefono());
            ps.setString(4, a.getCorreo());
            ps.setString(5, a.getDireccion());
            ps.setInt(6, a.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al actualizar adoptante: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(null, ps, con);
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM adoptantes WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al eliminar adoptante: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(null, ps, con);
        }
    }

    private void cerrarRecursos(ResultSet rs, PreparedStatement ps, Connection con) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException ignored) {
        }
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException ignored) {
        }
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ignored) {
        }
    }
}