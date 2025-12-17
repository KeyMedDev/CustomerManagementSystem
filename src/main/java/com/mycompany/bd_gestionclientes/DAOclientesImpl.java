/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bd_gestionclientes;

import com.mycompany.db.Database;
import com.mycompany.interfaces.DAOclientes;
import com.mycompany.models.cliente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author S1441s
 */
public class DAOclientesImpl extends Database implements DAOclientes{

    @Override
    public void registrar(cliente user) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO cliente(nombres, apellidos, telefono, DNI, email, provincia, fecha_registro) VALUES(?,?,?,?,?,?,?)");
            st.setString(1, user.getNombres());
            st.setString(2, user.getApellidos());
            st.setString(3, user.getTelefono());
            st.setString(4, user.getDNI());
            st.setString(5, user.getEmail());
            st.setString(6, user.getProvincia());
            st.setDate(7, java.sql.Date.valueOf(user.getFecha_registro()));
            st.executeUpdate();
            st.close();
        } catch(Exception e){
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(cliente user) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("UPDATE cliente SET nombres = ?, apellidos = ?, telefono = ?, DNI = ?, email = ?, provincia = ? WHERE id_cliente = ?;");
            st.setString(1, user.getNombres());
            st.setString(2, user.getApellidos());
            st.setString(3, user.getTelefono());
            st.setString(4, user.getDNI());
            st.setString(5, user.getEmail());
            st.setString(6, user.getProvincia());
            st.setInt(7, user.getId_cliente());
            st.executeUpdate();
            st.close();
        } catch(Exception e){
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void eliminar(int userId) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM cliente WHERE id_cliente = ?;");
            st.setInt(1, userId);
            st.executeUpdate();
            st.close();
        } catch(Exception e){
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public List<cliente> listar(String nombres) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        List<cliente>lista = null;
        try{
            this.Conectar();
            String Query = nombres.isEmpty() ? "SELECT * FROM cliente;" : "SELECT * FROM cliente WHERE nombres LIKE '%"+ nombres +"%';";
            PreparedStatement st = this.conexion.prepareStatement(Query);
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                cliente user = new cliente();
                user.setId_cliente(rs.getInt("id_cliente"));
                user.setNombres(rs.getString("nombres"));
                user.setApellidos(rs.getString("apellidos"));
                user.setTelefono(rs.getString("telefono"));
                user.setDNI(rs.getString("DNI"));
                user.setEmail(rs.getString("email"));
                user.setProvincia(rs.getString("Provincia"));
                user.setFecha_registro(rs.getDate("fecha_registro").toLocalDate());
                lista.add(user);
            }
            rs.close();
            st.close();
        } catch(Exception e){
            throw e;
        } finally {
            this.Cerrar();
        }
        return lista;
    }

    @Override
    public cliente getUserById(int userId) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         cliente user = new cliente();
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM cliente WHERE id_cliente = ? LIMIT 1;");
            st.setInt(1, userId);

            ResultSet rs = st.executeQuery();
            while(rs.next()){
                user.setId_cliente(rs.getInt("id_cliente"));
                user.setNombres(rs.getString("nombres"));
                user.setApellidos(rs.getString("apellidos"));
                user.setTelefono(rs.getString("telefono"));
                user.setDNI(rs.getString("DNI"));
                user.setEmail(rs.getString("email"));
                user.setProvincia(rs.getString("Provincia"));
            }
            rs.close();
            st.close();
        } catch(Exception e){
            throw e;
        } finally {
            this.Cerrar();
        }
        return user;
    }
}

