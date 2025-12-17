/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bd_gestionclientes;

import com.mycompany.db.Database;
import com.mycompany.interfaces.DAOdocentes;
import com.mycompany.models.docente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author S1441s
 */
public class DAOdocentesImpl extends Database implements DAOdocentes{

    @Override
    public void registrar(docente user) throws Exception {
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO docente(nombre, apellidos, telefono, DNI, email, Especialidad) VALUES(?,?,?,?,?,?)");
            st.setString(1, user.getNombre());
            st.setString(2, user.getApellidos());
            st.setString(3, user.getTelefono());
            st.setString(4, user.getDNI());
            st.setString(5, user.getEmail());
            st.setString(6, user.getEspecialidad());
            st.executeUpdate();
            st.close();
        } catch(Exception e){
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(docente user) throws Exception {
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("UPDATE docente SET nombre = ?, apellidos = ?, telefono = ?, DNI = ?, email = ?, especialidad = ? WHERE id_docente = ?;");
            st.setString(1, user.getNombre());
            st.setString(2, user.getApellidos());
            st.setString(3, user.getTelefono());
            st.setString(4, user.getDNI());
            st.setString(5, user.getEmail());
            st.setString(6, user.getEspecialidad());
            st.setInt(7, user.getId_docente());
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
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM docente WHERE id_docente = ?;");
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
    public List<docente> listar(String nombre) throws Exception {
        List<docente>lista = null;
        try{
            this.Conectar();
            String Query = nombre.isEmpty() ? "SELECT * FROM docente;" : "SELECT * FROM docente WHERE nombre LIKE '%"+ nombre +"%';";
            PreparedStatement st = this.conexion.prepareStatement(Query);
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                docente user = new docente();
                user.setId_docente(rs.getInt("id_docente"));
                user.setNombre(rs.getString("nombre"));
                user.setApellidos(rs.getString("apellidos"));
                user.setTelefono(rs.getString("telefono"));
                user.setDNI(rs.getString("DNI"));
                user.setEmail(rs.getString("email"));
                user.setEspecialidad(rs.getString("Especialidad"));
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
    public docente getUserById(int userId) throws Exception {
        docente user = new docente();
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM docente WHERE id_docente = ? LIMIT 1;");
            st.setInt(1, userId);

            ResultSet rs = st.executeQuery();
            while(rs.next()){
                user.setId_docente(rs.getInt("id_docente"));
                user.setNombre(rs.getString("nombre"));
                user.setApellidos(rs.getString("apellidos"));
                user.setTelefono(rs.getString("telefono"));
                user.setDNI(rs.getString("DNI"));
                user.setEmail(rs.getString("email"));
                user.setEspecialidad(rs.getString("Especialidad"));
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
