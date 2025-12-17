/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.models;

/**
 *
 * @author S1441s
 */
public class docente {
    private int id_docente;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String email;
    private String Especialidad;
    private String DNI;

    public void setId_docente(int id_docente) {
        this.id_docente = id_docente;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEspecialidad(String Especialidad) {
        this.Especialidad = Especialidad;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public int getId_docente() {
        return id_docente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getEspecialidad() {
        return Especialidad;
    }

    public String getDNI() {
        return DNI;
    }
}
