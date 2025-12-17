/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.interfaces;

import com.mycompany.models.notas;
import java.util.List;

/**
 *
 * @author S1441s
 */
public interface DAOnotas {
    public void registrar(notas user)throws Exception;
    public void modificar(notas user)throws Exception;
    public void eliminar(notas user)throws Exception;
    public List<notas> listar()throws Exception;
}
