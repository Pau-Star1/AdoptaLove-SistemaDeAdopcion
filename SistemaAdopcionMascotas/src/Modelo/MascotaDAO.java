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

public class MascotaDAO {

    private final Conexion conectar = new Conexion();

    public List<Mascota> listar() {
        List<Mascota> datos = new ArrayList<>();
        String sql = "SELECT * FROM mascotas";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Mascota m = new Mascota();
                m.setId(rs.getInt(1));
                m.setNombre(rs.getString(2));
                m.setEspecie(rs.getString(3));
                m.setRaza(rs.getString(4));
                m.setEdad(rs.getInt(5));
                m.setEstado(rs.getString(6));
                datos.add(m);
            }
        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        } finally {
            cerrarRecursos(rs, ps, con);
        }
        return datos;
    }

    public int agregar(Mascota m) {
        int r = 0;
        String sql = "INSERT INTO mascotas(nombre, especie, raza, edad, estado) VALUES (?, ?, ?, ?, ?)";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getEspecie());
            ps.setString(3, m.getRaza());
            ps.setInt(4, m.getEdad());
            ps.setString(5, m.getEstado());
            r = ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al agregar: " + e.getMessage());
        } finally {
            cerrarRecursos(null, ps, con);
        }
        return r;
    }

    public int actualizar(Mascota m) {
        int r = 0;
        String sql = "UPDATE mascotas SET nombre=?, especie=?, raza=?, edad=?, estado=? WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getEspecie());
            ps.setString(3, m.getRaza());
            ps.setInt(4, m.getEdad());
            ps.setString(5, m.getEstado());
            ps.setInt(6, m.getId());
            r = ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        } finally {
            cerrarRecursos(null, ps, con);
        }
        return r;
    }

    public int eliminar(int id) {
        int r = 0;
        String sql = "DELETE FROM mascotas WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            r = ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        } finally {
            cerrarRecursos(null, ps, con);
        }
        return r;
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