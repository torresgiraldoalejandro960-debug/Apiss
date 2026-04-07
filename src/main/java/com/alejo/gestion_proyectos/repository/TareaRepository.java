package com.alejo.gestion_proyectos.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.alejo.gestion_proyectos.db.ConexionDB;
import com.alejo.gestion_proyectos.model.Tarea;

@Repository
public class TareaRepository {

    public List<Tarea> listarTodos() {
        List<Tarea> tareas = new ArrayList<>();
        String sql = "SELECT * FROM tarea";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                Tarea t = new Tarea();
                t.setId(rs.getInt("id"));
                t.setNombre(rs.getString("nombre"));
                t.setTipo(rs.getString("tipo"));
                t.setEstado(rs.getString("estado"));
                t.setTiempoLimite(rs.getString("tiempo_limite"));
                t.setProyectoId(rs.getInt("proyectoId"));
                t.setPersonaId(rs.getInt("personaId"));
                tareas.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tareas;
    }

    public void crear(Tarea t) {
        String sql = "INSERT INTO tarea (nombre, tipo, estado, tiempolimite, proyectoId, personaId) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, t.getNombre());
            preparedStatement.setString(2, t.getTipo());
            preparedStatement.setString(3, t.getEstado());
            preparedStatement.setString(4, t.getTiempoLimite());
            preparedStatement.setInt(5, t.getProyectoId());
            preparedStatement.setInt(6, t.getPersonaId());
            preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actualizar(Tarea t) {
        String sql = "UPDATE tarea SET nombre=?, tipo=?, estado=?, tiempo_limite=?, proyectoId=?, personaId=? WHERE id=?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, t.getNombre());
            preparedStatement.setString(2, t.getTipo());
            preparedStatement.setString(3, t.getEstado());
            preparedStatement.setString(4, t.getTiempoLimite());
            preparedStatement.setInt(5, t.getProyectoId());
            preparedStatement.setInt(6, t.getPersonaId());
            preparedStatement.setInt(7, t.getId());
            preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM tarea WHERE id=?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}