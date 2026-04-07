package com.alejo.gestion_proyectos.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.alejo.gestion_proyectos.db.ConexionDB;
import com.alejo.gestion_proyectos.model.Persona;

@Repository
public class PersonaRepository {
    
    public List<Persona> listarTodos(){
        List<Persona> personas = new ArrayList<>();
        String sql = "SELECT * FROM persona";

        try (Connection connection = ConexionDB.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql); ResultSet rs = preparedStatement.executeQuery()){

            while (rs.next()) {
                Persona p = new Persona();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setEmail(rs.getString("email"));
                p.setCargo(rs.getString("cargo"));
                personas.add(p);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
         return personas;
    }
   


public void crear (Persona p ){
    String sql = "INSERT INTO persona (nombre, email, cargo) VALUES (?, ?, ?)";

    try(Connection connection = ConexionDB.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql) ) {

        preparedStatement.setString(1, p.getNombre());
        preparedStatement.setString(2, p.getEmail());
        preparedStatement.setString(3, p.getCargo());
        preparedStatement.executeUpdate();
        
    } catch (Exception e) {
        e.printStackTrace();
    }
}
public void actualizar (Persona p){ 
String sql = "UPDATE persona SET nombre=?, email=?, cargo=? WHERE id=?";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, p.getNombre());
            preparedStatement.setString(2, p.getEmail());
            preparedStatement.setString(3, p.getCargo());
            preparedStatement.setInt(4, p.getId());
            preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void eliminar (int id) {
        String sql = "DELETE FROM persona WHERE id =?";
        try(Connection connection = ConexionDB.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}