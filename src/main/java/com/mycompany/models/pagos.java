/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.models;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 *
 * @author S1441s
 */
public class pagos {
    private int id_pagos;
    private int id_curso;
    private int id_cliente;
    private LocalDate fecha_pago;
    private BigDecimal monto;
    private String Metodo_pago;

    public void setId_pagos(int id_pagos) {
        this.id_pagos = id_pagos;
    }

    public void setId_curso(int id_curso) {
        this.id_curso = id_curso;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public void setFecha_pago(LocalDate fecha_pago) {
        this.fecha_pago = fecha_pago;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public void setMetodo_pago(String Metodo_pago) {
        this.Metodo_pago = Metodo_pago;
    }

    public int getId_pagos() {
        return id_pagos;
    }

    public int getId_curso() {
        return id_curso;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public LocalDate getFecha_pago() {
        return fecha_pago;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public String getMetodo_pago() {
        return Metodo_pago;
    }
}
