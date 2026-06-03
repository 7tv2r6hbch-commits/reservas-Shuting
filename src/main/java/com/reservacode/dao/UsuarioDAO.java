package com.reservacode.dao;

import com.reservacode.db.ConexionBD;
import com.reservacode.model.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {
                Usuario usuario = new Usuario();

                usuario.setId(resultado.getInt("id"));
                usuario.setNombre(resultado.getString("nombre"));
                usuario.setEmail(resultado.getString("email"));

                lista.add(usuario);
            }

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al listar usuarios");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public void insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios(nombre, email) VALUES (?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setString(1, usuario.getNombre());
            sentencia.setString(2, usuario.getEmail());

            sentencia.executeUpdate();

            conexion.close();

            System.out.println("Usuario insertado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar usuario");
            System.out.println(e.getMessage());
        }
    }

    public void modificarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre = ?, email = ? WHERE id = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setString(1, usuario.getNombre());
            sentencia.setString(2, usuario.getEmail());
            sentencia.setInt(3, usuario.getId());

            sentencia.executeUpdate();

            conexion.close();

            System.out.println("Usuario modificado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al modificar usuario");
            System.out.println(e.getMessage());
        }
    }

    public void eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setInt(1, id);

            sentencia.executeUpdate();

            conexion.close();

            System.out.println("Usuario eliminado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario");
            System.out.println(e.getMessage());
        }
    }
}