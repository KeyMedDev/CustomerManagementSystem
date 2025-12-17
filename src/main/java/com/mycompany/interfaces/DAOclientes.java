/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.interfaces;

import com.mycompany.models.cliente;
import java.util.List;

/**
 *
 * @author S1441s
 */
public interface DAOclientes {
    public void registrar(cliente user)throws Exception;
    public void modificar(cliente user)throws Exception;
    public void eliminar(int userId)throws Exception;
    public List<cliente> listar(String nombres)throws Exception;
    public cliente getUserById(int userId) throws Exception;
}
