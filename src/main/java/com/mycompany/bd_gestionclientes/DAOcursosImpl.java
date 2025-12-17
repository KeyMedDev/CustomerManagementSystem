package com.mycompany.bd_gestionclientes;

import com.mycompany.db.Database;
import com.mycompany.interfaces.DAOcursos;
import com.mycompany.models.cursos;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author S1441s
 */
public class DAOcursosImpl extends Database implements DAOcursos {

    @Override
    public void registrar(cursos user) throws Exception {
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO cursos(id_docente, nombre_curso, precio, modalidad, duracion_horas, nivel, cupo_maximo) VALUES(?,?,?,?,?,?,?)");
            st.setInt(1, user.getId_docente());
            st.setString(2, user.getNombre_curso());
            st.setString(3, user.getPrecio());
            st.setString(4, user.getModalidad());
            st.setString(5, user.getDuracion_horas());
            st.setString(6, user.getNivel());
            st.setString(7, user.getCupo_maximo());
            st.executeUpdate();
            st.close();
        } catch(Exception e){
            throw e;
        } finally {
            this.Cerrar();
        }
    }

    @Override
    public void modificar(cursos user) throws Exception {
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("UPDATE cursos SET nombre_curso = ?, precio = ?, modalidad = ?, duracion_horas = ?, nivel = ?, cupo_maximo = ?, id_docente = ? WHERE id_curso = ?;");
            st.setString(1, user.getNombre_curso());
            st.setString(2, user.getPrecio());
            st.setString(3, user.getModalidad());
            st.setString(4, user.getDuracion_horas());
            st.setString(5, user.getNivel());
            st.setString(6, user.getCupo_maximo());
            st.setInt(7, user.getId_curso());
            st.setInt(8, user.getId_docente());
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
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM cursos WHERE id_curso = ?;");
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
    public List<cursos> listar(String nombre_curso) throws Exception {
        List<cursos>lista = null;
        try{
            this.Conectar();
            String Query = nombre_curso.isEmpty() ? "SELECT * FROM cursos;" : "SELECT * FROM cursos WHERE nombre_curso LIKE '%"+ nombre_curso +"%';";
            PreparedStatement st = this.conexion.prepareStatement(Query);
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                cursos user = new cursos();
                user.setId_curso(rs.getInt("id_curso"));
                user.setId_docente(rs.getInt("id_docente"));
                user.setNombre_curso(rs.getString("nombre_curso"));
                user.setPrecio(rs.getString("precio"));
                user.setModalidad(rs.getString("modalidad"));
                user.setDuracion_horas(rs.getString("duracion_horas"));
                user.setNivel(rs.getString("nivel"));
                user.setCupo_maximo(rs.getString("cupo_maximo"));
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
    public cursos getUserById(int userId) throws Exception {
        cursos user = new cursos();
        try{
            this.Conectar();
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM cursos WHERE id_curso = ? LIMIT 1;");
            st.setInt(1, userId);

            ResultSet rs = st.executeQuery();
            while(rs.next()){
                user.setId_curso(rs.getInt("id_curso"));
                user.setId_docente(rs.getInt("id_docente"));
                user.setNombre_curso(rs.getString("nombre_curso"));
                user.setPrecio(rs.getString("precio"));
                user.setModalidad(rs.getString("modalidad"));
                user.setDuracion_horas(rs.getString("duracion_horas"));
                user.setNivel(rs.getString("nivel"));
                user.setCupo_maximo(rs.getString("cupo_maximo"));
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
