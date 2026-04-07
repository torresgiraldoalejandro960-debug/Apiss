package com.alejo.gestion_proyectos.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.alejo.gestion_proyectos.db.ConexionDB;
import com.alejo.gestion_proyectos.model.Proyecto;

@Repository
public class ProyectoRepository {

    public List<Proyecto> listarTodos() {
        List<Proyecto> proyectos = new ArrayList<>();
        String sql = "SELECT * FROM proyecto";

        try (Connection connection = ConexionDB.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                Proyecto p = new Proyecto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setFechaInicio(rs.getString("fecha_inicio"));
                p.setEstado(rs.getString("estado"));
                proyectos.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return proyectos;
    }

    public void crear(Proyecto p) {
        String sql = "INSERT INTO proyecto (nombre, descripcion, fecha_inicio, estado) VALUES (?, ?, ?, ?)";

        try (Connection connection = ConexionDB.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, p.getNombre());
            preparedStatement.setString(2, p.getDescripcion());
            preparedStatement.setString(3, p.getFechaInicio());
            preparedStatement.setString(4, p.getEstado());
            preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actualizar(Proyecto p) {
    
        String sql = "UPDATE proyecto SET nombre=?, descripcion=?, fecha_inicio=?, estado=? WHERE id=?";

        try (Connection connection = ConexionDB.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, p.getNombre());
            preparedStatement.setString(2, p.getDescripcion());
            preparedStatement.setString(3, p.getFechaInicio());
            preparedStatement.setString(4, p.getEstado());
            preparedStatement.setInt(5, p.getId());
            preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM proyecto WHERE id=?";

        try (Connection connection = ConexionDB.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
