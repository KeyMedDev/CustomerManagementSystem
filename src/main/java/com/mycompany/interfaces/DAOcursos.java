/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.interfaces;

import com.mycompany.models.cursos;
import java.util.List;

/**
 *
 * @author S1441s
 */
public interface DAOcursos {
    public void registrar(cursos user)throws Exception;
    public void modificar(cursos user)throws Exception;
    public void eliminar(int userId)throws Exception;
    public List<cursos> listar(String nombre_curso)throws Exception;
    public cursos getUserById(int userId) throws Exception;
}
