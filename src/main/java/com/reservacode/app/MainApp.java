package com.reservacode.app;

import com.reservacode.dao.RecursoDAO;
import com.reservacode.dao.ReservaDAO;
import com.reservacode.dao.UsuarioDAO;
import com.reservacode.model.Recurso;
import com.reservacode.model.Reserva;
import com.reservacode.model.Usuario;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class MainApp extends Application {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final RecursoDAO recursoDAO = new RecursoDAO();
    private final ReservaDAO reservaDAO = new ReservaDAO();

    private final TableView<Usuario> tablaUsuarios = new TableView<>();
    private final TableView<Recurso> tablaRecursos = new TableView<>();
    private final TableView<Reserva> tablaReservas = new TableView<>();

    private final TextField txtNombreUsuario = new TextField();
    private final TextField txtEmailUsuario = new TextField();

    private final TextField txtNombreRecurso = new TextField();
    private final TextField txtTipoRecurso = new TextField();

    private final TextField txtUsuarioId = new TextField();
    private final TextField txtRecursoId = new TextField();
    private final DatePicker dateFecha = new DatePicker(LocalDate.now());

    @Override
    public void start(Stage stage) {
        TabPane panel = new TabPane();

        Tab tabUsuarios = new Tab("Usuarios", crearVistaUsuarios());
        Tab tabRecursos = new Tab("Recursos", crearVistaRecursos());
        Tab tabReservas = new Tab("Reservas", crearVistaReservas());

        tabUsuarios.setClosable(false);
        tabRecursos.setClosable(false);
        tabReservas.setClosable(false);

        panel.getTabs().addAll(tabUsuarios, tabRecursos, tabReservas);

        cargarDatos();

        Scene scene = new Scene(panel, 850, 550);

        stage.setTitle("ReservasCode");
        stage.setScene(scene);
        stage.show();
    }

    private VBox crearVistaUsuarios() {
        TableColumn<Usuario, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        TableColumn<Usuario, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getNombre()));

        TableColumn<Usuario, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getEmail()));

        tablaUsuarios.getColumns().addAll(colId, colNombre, colEmail);

        txtNombreUsuario.setPromptText("Nombre");
        txtEmailUsuario.setPromptText("Email");

        Button btnInsertar = new Button("Insertar");
        Button btnModificar = new Button("Modificar");
        Button btnEliminar = new Button("Eliminar");

        btnInsertar.setOnAction(e -> insertarUsuario());
        btnModificar.setOnAction(e -> modificarUsuario());
        btnEliminar.setOnAction(e -> eliminarUsuario());

        tablaUsuarios.setOnMouseClicked(e -> {
            Usuario usuario = tablaUsuarios.getSelectionModel().getSelectedItem();

            if (usuario != null) {
                txtNombreUsuario.setText(usuario.getNombre());
                txtEmailUsuario.setText(usuario.getEmail());
            }
        });

        HBox formulario = new HBox(10, txtNombreUsuario, txtEmailUsuario);
        HBox botones = new HBox(10, btnInsertar, btnModificar, btnEliminar);

        VBox caja = new VBox(10, new Label("Gestion de usuarios"), tablaUsuarios, formulario, botones);
        caja.setStyle("-fx-padding: 15;");

        return caja;
    }

    private VBox crearVistaRecursos() {
        TableColumn<Recurso, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        TableColumn<Recurso, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getNombre()));

        TableColumn<Recurso, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getTipo()));

        tablaRecursos.getColumns().addAll(colId, colNombre, colTipo);

        txtNombreRecurso.setPromptText("Nombre recurso");
        txtTipoRecurso.setPromptText("Tipo");

        Button btnInsertar = new Button("Insertar");
        Button btnModificar = new Button("Modificar");
        Button btnEliminar = new Button("Eliminar");

        btnInsertar.setOnAction(e -> insertarRecurso());
        btnModificar.setOnAction(e -> modificarRecurso());
        btnEliminar.setOnAction(e -> eliminarRecurso());

        tablaRecursos.setOnMouseClicked(e -> {
            Recurso recurso = tablaRecursos.getSelectionModel().getSelectedItem();

            if (recurso != null) {
                txtNombreRecurso.setText(recurso.getNombre());
                txtTipoRecurso.setText(recurso.getTipo());
            }
        });

        HBox formulario = new HBox(10, txtNombreRecurso, txtTipoRecurso);
        HBox botones = new HBox(10, btnInsertar, btnModificar, btnEliminar);

        VBox caja = new VBox(10, new Label("Gestion de recursos"), tablaRecursos, formulario, botones);
        caja.setStyle("-fx-padding: 15;");

        return caja;
    }

    private VBox crearVistaReservas() {
        TableColumn<Reserva, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        TableColumn<Reserva, Integer> colUsuario = new TableColumn<>("Usuario ID");
        colUsuario.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getUsuarioId()).asObject());

        TableColumn<Reserva, Integer> colRecurso = new TableColumn<>("Recurso ID");
        colRecurso.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getRecursoId()).asObject());

        TableColumn<Reserva, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getFecha().toString()));

        tablaReservas.getColumns().addAll(colId, colUsuario, colRecurso, colFecha);

        txtUsuarioId.setPromptText("Usuario ID");
        txtRecursoId.setPromptText("Recurso ID");
        dateFecha.setValue(LocalDate.now());

        Button btnInsertar = new Button("Nueva reserva");
        Button btnModificar = new Button("Modificar");
        Button btnEliminar = new Button("Cancelar reserva");

        btnInsertar.setOnAction(e -> insertarReserva());
        btnModificar.setOnAction(e -> modificarReserva());
        btnEliminar.setOnAction(e -> eliminarReserva());

        tablaReservas.setOnMouseClicked(e -> {
            Reserva reserva = tablaReservas.getSelectionModel().getSelectedItem();

            if (reserva != null) {
                txtUsuarioId.setText(String.valueOf(reserva.getUsuarioId()));
                txtRecursoId.setText(String.valueOf(reserva.getRecursoId()));
                dateFecha.setValue(reserva.getFecha());
            }
        });

        HBox formulario = new HBox(10, txtUsuarioId, txtRecursoId, dateFecha);
        HBox botones = new HBox(10, btnInsertar, btnModificar, btnEliminar);

        VBox caja = new VBox(10, new Label("Gestion de reservas"), tablaReservas, formulario, botones);
        caja.setStyle("-fx-padding: 15;");

        return caja;
    }

    private void cargarDatos() {
        tablaUsuarios.setItems(FXCollections.observableArrayList(usuarioDAO.listarUsuarios()));
        tablaRecursos.setItems(FXCollections.observableArrayList(recursoDAO.listarRecursos()));
        tablaReservas.setItems(FXCollections.observableArrayList(reservaDAO.listarReservas()));
    }

    private void insertarUsuario() {
        Usuario usuario = new Usuario();

        usuario.setNombre(txtNombreUsuario.getText());
        usuario.setEmail(txtEmailUsuario.getText());

        usuarioDAO.insertarUsuario(usuario);
        limpiarUsuario();
        cargarDatos();
    }

    private void modificarUsuario() {
        Usuario usuario = tablaUsuarios.getSelectionModel().getSelectedItem();

        if (usuario != null) {
            usuario.setNombre(txtNombreUsuario.getText());
            usuario.setEmail(txtEmailUsuario.getText());

            usuarioDAO.modificarUsuario(usuario);
            limpiarUsuario();
            cargarDatos();
        }
    }

    private void eliminarUsuario() {
        Usuario usuario = tablaUsuarios.getSelectionModel().getSelectedItem();

        if (usuario != null) {
            usuarioDAO.eliminarUsuario(usuario.getId());
            limpiarUsuario();
            cargarDatos();
        }
    }

    private void insertarRecurso() {
        Recurso recurso = new Recurso();

        recurso.setNombre(txtNombreRecurso.getText());
        recurso.setTipo(txtTipoRecurso.getText());

        recursoDAO.insertarRecurso(recurso);
        limpiarRecurso();
        cargarDatos();
    }

    private void modificarRecurso() {
        Recurso recurso = tablaRecursos.getSelectionModel().getSelectedItem();

        if (recurso != null) {
            recurso.setNombre(txtNombreRecurso.getText());
            recurso.setTipo(txtTipoRecurso.getText());

            recursoDAO.modificarRecurso(recurso);
            limpiarRecurso();
            cargarDatos();
        }
    }

    private void eliminarRecurso() {
        Recurso recurso = tablaRecursos.getSelectionModel().getSelectedItem();

        if (recurso != null) {
            recursoDAO.eliminarRecurso(recurso.getId());
            limpiarRecurso();
            cargarDatos();
        }
    }

    private void insertarReserva() {
        Reserva reserva = new Reserva();

        reserva.setUsuarioId(Integer.parseInt(txtUsuarioId.getText()));
        reserva.setRecursoId(Integer.parseInt(txtRecursoId.getText()));
        reserva.setFecha(dateFecha.getValue());

        reservaDAO.insertarReserva(reserva);
        limpiarReserva();
        cargarDatos();
    }

    private void modificarReserva() {
        Reserva reserva = tablaReservas.getSelectionModel().getSelectedItem();

        if (reserva != null) {
            reserva.setUsuarioId(Integer.parseInt(txtUsuarioId.getText()));
            reserva.setRecursoId(Integer.parseInt(txtRecursoId.getText()));
            reserva.setFecha(dateFecha.getValue());

            reservaDAO.modificarReserva(reserva);
            limpiarReserva();
            cargarDatos();
        }
    }

    private void eliminarReserva() {
        Reserva reserva = tablaReservas.getSelectionModel().getSelectedItem();

        if (reserva != null) {
            reservaDAO.eliminarReserva(reserva.getId());
            limpiarReserva();
            cargarDatos();
        }
    }

    private void limpiarUsuario() {
        txtNombreUsuario.clear();
        txtEmailUsuario.clear();
    }

    private void limpiarRecurso() {
        txtNombreRecurso.clear();
        txtTipoRecurso.clear();
    }

    private void limpiarReserva() {
        txtUsuarioId.clear();
        txtRecursoId.clear();
        dateFecha.setValue(LocalDate.now());
    }

    public static void main(String[] args) {
        launch();
    }
}