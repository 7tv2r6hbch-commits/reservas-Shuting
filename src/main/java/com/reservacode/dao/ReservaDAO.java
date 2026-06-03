package com.reservacode.dao;

import com.reservacode.db.ConexionBD;
import com.reservacode.model.Reserva;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public List<Reserva> listarReservas() {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reservas";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {
                Reserva reserva = new Reserva();

                reserva.setId(resultado.getInt("id"));
                reserva.setUsuarioId(resultado.getInt("usuario_id"));
                reserva.setRecursoId(resultado.getInt("recurso_id"));
                reserva.setFecha(resultado.getDate("fecha").toLocalDate());

                lista.add(reserva);
            }

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error al listar reservas");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public void insertarReserva(Reserva reserva) {
        String sql = "INSERT INTO reservas(usuario_id, recurso_id, fecha) VALUES (?, ?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setInt(1, reserva.getUsuarioId());
            sentencia.setInt(2, reserva.getRecursoId());
            sentencia.setDate(3, Date.valueOf(reserva.getFecha()));

            sentencia.executeUpdate();
            conexion.close();

            System.out.println("Reserva insertada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar reserva");
            System.out.println(e.getMessage());
        }
    }

    public void modificarReserva(Reserva reserva) {
        String sql = "UPDATE reservas SET usuario_id = ?, recurso_id = ?, fecha = ? WHERE id = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setInt(1, reserva.getUsuarioId());
            sentencia.setInt(2, reserva.getRecursoId());
            sentencia.setDate(3, Date.valueOf(reserva.getFecha()));
            sentencia.setInt(4, reserva.getId());

            sentencia.executeUpdate();
            conexion.close();

            System.out.println("Reserva modificada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al modificar reserva");
            System.out.println(e.getMessage());
        }
    }

    public void eliminarReserva(int id) {
        String sql = "DELETE FROM reservas WHERE id = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setInt(1, id);

            sentencia.executeUpdate();
            conexion.close();

            System.out.println("Reserva eliminada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al eliminar reserva");
            System.out.println(e.getMessage());
        }
    }
}