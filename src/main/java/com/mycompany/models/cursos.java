/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.models;

/**
 *
 * @author S1441s
 */
public class cursos {
    private int id_curso;
    private int id_docente;
    private String nombre_curso;
    private String precio;
    private String modalidad;
    private String duracion_horas;
    private String nivel;
    private String cupo_maximo;

    public void setId_curso(int id_curso) {
        this.id_curso = id_curso;
    }

    public void setId_docente(int id_docente) {
        this.id_docente = id_docente;
    }

    public void setNombre_curso(String nombre_curso) {
        this.nombre_curso = nombre_curso;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public void setDuracion_horas(String duracion_horas) {
        this.duracion_horas = duracion_horas;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public void setCupo_maximo(String cupo_maximo) {
        this.cupo_maximo = cupo_maximo;
    }

    public int getId_curso() {
        return id_curso;
    }

    public int getId_docente() {
        return id_docente;
    }

    public String getNombre_curso() {
        return nombre_curso;
    }

    public String getPrecio() {
        return precio;
    }

    public String getModalidad() {
        return modalidad;
    }

    public String getDuracion_horas() {
        return duracion_horas;
    }

    public String getNivel() {
        return nivel;
    }

    public String getCupo_maximo() {
        return cupo_maximo;
    }
}
