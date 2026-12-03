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

public class SolicitudDAO {

    private final Conexion conexion = new Conexion();

    public List<Solicitud> listar() {
        List<Solicitud> lista = new ArrayList<>();
        String sql = "SELECT * FROM solicitudes";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Solicitud s = new Solicitud();
                s.setId(rs.getInt("id"));
                s.setIdMascotas(rs.getInt("id_mascota"));
                s.setIdAdoptantes(rs.getInt("id_adoptante"));
                s.setFecha(rs.getString("fecha"));
                s.setEstadoSolicitud(rs.getString("estado_solicitud"));
                lista.add(s);
            }
        } catch (Exception e) {
            System.out.println("Error al listar solicitudes: " + e.getMessage());
        } finally {
            cerrarRecursos(rs, ps, con);
        }
        return lista;
    }

    public boolean agregar(Solicitud s) {
        String sql = "INSERT INTO solicitudes(id_mascota, id_adoptante, fecha, estado_solicitud) VALUES(?, ?, ?, ?)";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, s.getIdMascotas());
            ps.setInt(2, s.getIdAdoptantes());
            ps.setString(3, s.getFecha());
            ps.setString(4, s.getEstadoSolicitud());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar solicitud: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(null, ps, con);
        }
    }

    public boolean actualizar(Solicitud s) {
        String sql = "UPDATE solicitudes SET id_mascota=?, id_adoptante=?, fecha=?, estado_solicitud=? WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, s.getIdMascotas());
            ps.setInt(2, s.getIdAdoptantes());
            ps.setString(3, s.getFecha());
            ps.setString(4, s.getEstadoSolicitud());
            ps.setInt(5, s.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al actualizar solicitud: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(null, ps, con);
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM solicitudes WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al eliminar solicitud: " + e.getMessage());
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