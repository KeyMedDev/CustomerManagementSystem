/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.interfaces;

import com.mycompany.models.docente;
import java.util.List;

/**
 *
 * @author S1441s
 */
public interface DAOdocentes {
    public void registrar(docente user)throws Exception;
    public void modificar(docente user)throws Exception;
    public void eliminar(int userId)throws Exception;
    public List<docente> listar(String nombres)throws Exception;
    public docente getUserById(int userId) throws Exception;
}
