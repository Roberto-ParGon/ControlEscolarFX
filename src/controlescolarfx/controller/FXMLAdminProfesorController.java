/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx.controller;

import controlescolarfx.dominio.ProfesorImp;
import controlescolarfx.dto.Respuesta;
import controlescolarfx.interfaz.INotificador;
import controlescolarfx.pojo.Profesor;
import controlescolarfx.utilidad.Utilidades;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Lenovo
 */
public class FXMLAdminProfesorController implements Initializable, INotificador {

    @FXML
    private TextField tfBuscarProfesor;
    @FXML
    private TableView<Profesor> tvProfesores;
    @FXML
    private TableColumn colNoPersonal;
    @FXML
    private TableColumn colNombre;
    @FXML
    private TableColumn colApellidoPaterno;
    @FXML
    private TableColumn colApellidoMaterno;
    @FXML
    private TableColumn colFechaContratacion;
    @FXML
    private TableColumn colRol;
    private ObservableList<Profesor> profesores;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurarTabla();
        cargarInformacionProfesores();
    }

    @FXML
    private void clickIrRegistrar(ActionEvent event) {
        irFormulario(null);
    }

    @FXML
    private void clickIrEditar(ActionEvent event) {
        Profesor profesor = tvProfesores.getSelectionModel().getSelectedItem();
        if (profesor != null) {
            irFormulario(profesor);
        } else {
            Utilidades.mostrarAlertaSimple("Error de selección", "Selecciona un profesor para editar.", Alert.AlertType.WARNING);
        }

    }

    @FXML
    private void clickIrEliminar(ActionEvent event) {

        Profesor profesor = tvProfesores.getSelectionModel().getSelectedItem();
        if (profesor != null) {
            boolean confirmacion = Utilidades.mostrarAlertaConfirmacion("¿Eliminar profesor?", "¿Estás seguro de eliminar la información del profesor " + profesor.getNombre() + "?" + "\nAl eliminar la información ya no se puede recuperar");

            if (confirmacion) {
                eliminarProfesor(profesor);
            }

        } else {
            Utilidades.mostrarAlertaSimple("Error de selección", "Selecciona un profesor para eliminar.", Alert.AlertType.WARNING);

        }

    }

    private void eliminarProfesor(Profesor profesor) {
        Respuesta respuesta = ProfesorImp.eliminar(profesor.getIdProfesor());

        if (!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Eliminación exitosa.", "La información del profesor(a)" + profesor.getNombre() + " fue eliminada exitosamente.", Alert.AlertType.INFORMATION);
            cargarInformacionProfesores();
        } else {
            Utilidades.mostrarAlertaSimple("Error al eliminar.", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }

    }

    private void configurarTabla() {
        colNoPersonal.setCellValueFactory(new PropertyValueFactory("noPersonal"));
        colNombre.setCellValueFactory(new PropertyValueFactory("nombre"));
        colApellidoPaterno.setCellValueFactory(new PropertyValueFactory("apellidoPaterno"));
        colApellidoMaterno.setCellValueFactory(new PropertyValueFactory("apellidoMaterno"));
        colFechaContratacion.setCellValueFactory(new PropertyValueFactory("fechaContratacion"));
        colRol.setCellValueFactory(new PropertyValueFactory("rol"));

    }

    private void cargarInformacionProfesores() {
        HashMap<String, Object> respuesta = ProfesorImp.obtenerTodos();
        boolean esError = (boolean) respuesta.get("error");
        if (!esError) {
            List<Profesor> profesoresAPI = (List<Profesor>) respuesta.get("profesores");
            profesores = FXCollections.observableArrayList();
            profesores.addAll(profesoresAPI);
            tvProfesores.setItems(profesores);
        } else {
            Utilidades.mostrarAlertaSimple("Error al cargar",
                    "" + respuesta.get("mensaje"), Alert.AlertType.ERROR);
        }
    }

    private void irFormulario(Profesor profesor) {
        try {
            FXMLLoader cargador = new FXMLLoader(getClass().getResource("/controlescolarfx/view/FXMLFormularioProfesor.fxml"));
            Parent vista = cargador.load();
            FXMLFormularioProfesorController controlador = cargador.getController();
            controlador.inicializarDatos(profesor, this);
            Scene escena = new Scene(vista);
            Stage escenario = new Stage();
            escenario.setTitle("Añadir nuevo profesor");
            escenario.initModality(Modality.APPLICATION_MODAL);
            escenario.setScene(escena);
            escenario.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void notificarOperacionExitosa(String operacion, String nombre) {
        System.out.println("Operación:" + operacion + ", Nombre: " + nombre);
        cargarInformacionProfesores();

    }

    @FXML
    private void clicIrSeleccionFoto(ActionEvent event) {
        Profesor profesor = tvProfesores.getSelectionModel().getSelectedItem();

        if (profesor != null) {
            irSeleccionarFoto(profesor);
        } else {
            Utilidades.mostrarAlertaSimple("Seleccionar un profesor", "Para seleccionar una foto se debe seleccionar un profesor.", Alert.AlertType.WARNING);
        }

    }

    private void irSeleccionarFoto(Profesor profesor) {
        try {
            FXMLLoader cargador = new FXMLLoader(getClass().getResource("/controlescolarfx/view/FXMLSeleccionFotografia.fxml"));
            Parent vista = cargador.load();
            FXMLSeleccionFotografiaController controlador = cargador.getController();
            controlador.inicializarDatos(profesor.getIdProfesor());
            Scene escena = new Scene(vista);
            Stage escenario = new Stage();
            escenario.setTitle("Seleccionar fotografía del profesor");
            escenario.initModality(Modality.APPLICATION_MODAL);
            escenario.setScene(escena);
            escenario.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
