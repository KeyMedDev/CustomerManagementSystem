/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.interfaces;

import com.mycompany.models.pagos;
import java.util.List;

/**
 *
 * @author S1441s
 */
public interface DAOpagos {
    public void registrar(pagos user)throws Exception;
    public void modificar(pagos user)throws Exception;
    public void eliminar(pagos user)throws Exception;
    public List<pagos> listar()throws Exception;
}
