package com.reservacode.dao;

import com.reservacode.db.ConexionBD;
import com.reservacode.model.Recurso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecursoDAO {

    public List<Recurso> listarRecursos() {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM recursos";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {
                Recurso recurso = new Recurso();

                recurso.setId(resultado.getInt("id"));
                recurso.setNombre(resultado.getString("nombre"));
                recurso.setTipo(resultado.getString("tipo"));

                lista.add(recurso);
            }

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al listar recursos");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public void insertarRecurso(Recurso recurso) {
        String sql = "INSERT INTO recursos(nombre, tipo) VALUES (?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setString(1, recurso.getNombre());
            sentencia.setString(2, recurso.getTipo());

            sentencia.executeUpdate();
            conexion.close();

            System.out.println("Recurso insertado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar recurso");
            System.out.println(e.getMessage());
        }
    }

    public void modificarRecurso(Recurso recurso) {
        String sql = "UPDATE recursos SET nombre = ?, tipo = ? WHERE id = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setString(1, recurso.getNombre());
            sentencia.setString(2, recurso.getTipo());
            sentencia.setInt(3, recurso.getId());

            sentencia.executeUpdate();
            conexion.close();

            System.out.println("Recurso modificado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al modificar recurso");
            System.out.println(e.getMessage());
        }
    }

    public void eliminarRecurso(int id) {
        String sql = "DELETE FROM recursos WHERE id = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setInt(1, id);

            sentencia.executeUpdate();
            conexion.close();

            System.out.println("Recurso eliminado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al eliminar recurso");
            System.out.println(e.getMessage());
        }
    }
}