/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.models;

import java.time.LocalDate;

/**
 *
 * @author S1441s
 */
public class certificados {
    private int id_certificados;
    private int id_cliente;
    private int id_curso;
    private LocalDate Fecha_emision;
    private String codigo_unico;
    private String  URL_certificado;

    public int getId_certificados() {
        return id_certificados;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public int getId_curso() {
        return id_curso;
    }

    public LocalDate getFecha_emision() {
        return Fecha_emision;
    }

    public String getCodigo_unico() {
        return codigo_unico;
    }

    public String getURL_certificado() {
        return URL_certificado;
    }

    public void setId_certificados(int id_certificados) {
        this.id_certificados = id_certificados;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public void setId_curso(int id_curso) {
        this.id_curso = id_curso;
    }

    public void setFecha_emision(LocalDate Fecha_emision) {
        this.Fecha_emision = Fecha_emision;
    }

    public void setCodigo_unico(String codigo_unico) {
        this.codigo_unico = codigo_unico;
    }

    public void setURL_certificado(String URL_certificado) {
        this.URL_certificado = URL_certificado;
    }
}
