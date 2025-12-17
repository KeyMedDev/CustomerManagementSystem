/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.models;

import java.math.BigDecimal;

/**
 *
 * @author S1441s
 */
public class notas {
    private int id_notas;
    private int id_cliente;
    private int id_curso;
    private BigDecimal pc1;
    private BigDecimal pc2;
    private BigDecimal pc3;
    private BigDecimal examen;
    private BigDecimal puntaje_total;
    private String estado;

    public void setId_notas(int id_notas) {
        this.id_notas = id_notas;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public void setId_curso(int id_curso) {
        this.id_curso = id_curso;
    }

    public void setPc1(BigDecimal pc1) {
        this.pc1 = pc1;
    }

    public void setPc2(BigDecimal pc2) {
        this.pc2 = pc2;
    }

    public void setPc3(BigDecimal pc3) {
        this.pc3 = pc3;
    }

    public void setExamen(BigDecimal examen) {
        this.examen = examen;
    }

    public void setPuntaje_total(BigDecimal puntaje_total) {
        this.puntaje_total = puntaje_total;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getId_notas() {
        return id_notas;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public int getId_curso() {
        return id_curso;
    }

    public BigDecimal getPc1() {
        return pc1;
    }

    public BigDecimal getPc2() {
        return pc2;
    }

    public BigDecimal getPc3() {
        return pc3;
    }

    public BigDecimal getExamen() {
        return examen;
    }

    public BigDecimal getPuntaje_total() {
        return puntaje_total;
    }

    public String getEstado() {
        return estado;
    }
}
