/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.interfaces;

import com.mycompany.models.certificados;
import java.util.List;

/**
 *
 * @author S1441s
 */
public interface DAOcertificados {
    public void registrar(certificados user)throws Exception;
    public void modificar(certificados user)throws Exception;
    public void eliminar(certificados user)throws Exception;
    public List<certificados> listar()throws Exception;
}
