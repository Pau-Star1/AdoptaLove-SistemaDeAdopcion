/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Solicitud {
    private int id;
    private int idMascotas;
    private int idAdoptantes;
    private String fecha;
    private String estadoSolicitud;

    public Solicitud() {}

    public Solicitud(int id, int idMascotas, int idAdoptantes, String fecha, String estadoSolicitud) {
        this.id = id;
        this.idMascotas = idMascotas;
        this.idAdoptantes = idAdoptantes;
        this.fecha = fecha;
        this.estadoSolicitud = estadoSolicitud;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdMascotas() { return idMascotas; }
    public void setIdMascotas(int idMascotas) { this.idMascotas = idMascotas; }

    public int getIdAdoptantes() { return idAdoptantes; }
    public void setIdAdoptantes(int idAdoptantes) { this.idAdoptantes = idAdoptantes; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getEstadoSolicitud() { return estadoSolicitud; }
    public void setEstadoSolicitud(String estadoSolicitud) { this.estadoSolicitud = estadoSolicitud; }
}

