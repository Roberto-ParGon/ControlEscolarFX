/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx.controller;

import controlescolarfx.dominio.CatalogoImp;
import controlescolarfx.dominio.ProfesorImp;
import controlescolarfx.dto.Respuesta;
import controlescolarfx.interfaz.INotificador;
import controlescolarfx.pojo.Profesor;
import controlescolarfx.pojo.Rol;
import controlescolarfx.utilidad.Constantes;
import controlescolarfx.utilidad.Utilidades;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Lenovo
 */
public class FXMLFormularioProfesorController implements Initializable {

    @FXML
    private TextField tfNoPersonal;
    @FXML
    private TextField tfNombre;
    @FXML
    private TextField tfApPaterno;
    @FXML
    private TextField tfApMaterno;
    @FXML
    private DatePicker dpFechaNacimiento;
    @FXML
    private DatePicker dpFechaContratacion;
    @FXML
    private TextField tfPassword;
    @FXML
    private ComboBox<Rol> cbRol;
    private ObservableList<Rol> roles;
    private Profesor profesorEdicion;
    private INotificador observador;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        cargarRoles();
    }

    public void inicializarDatos(Profesor profesorEdicion, INotificador observador) {
        this.profesorEdicion = profesorEdicion;
        this.observador = observador;

        if (profesorEdicion != null) {
            tfNoPersonal.setText(profesorEdicion.getNoPersonal());
            tfNombre.setText(profesorEdicion.getNombre());
            tfApPaterno.setText(profesorEdicion.getApellidoPaterno());
            tfApMaterno.setText(profesorEdicion.getApellidoMaterno());
            dpFechaNacimiento.setValue(LocalDate.parse(profesorEdicion.getFechaNacimiento()));
            dpFechaContratacion.setValue(LocalDate.parse(profesorEdicion.getFechaContratacion()));
            int pos = obtenerPosicionRol(profesorEdicion.getIdRol());
            cbRol.getSelectionModel().select(pos);
            tfPassword.setVisible(false);
            tfNoPersonal.setDisable(true);
        }

    }

    @FXML
    private void clicBtnGuardar(ActionEvent event) {
        if (sonCamposValidos()) {
            Profesor profesor = new Profesor();
            profesor.setNoPersonal(tfNoPersonal.getText());
            profesor.setNombre(tfNombre.getText());
            profesor.setPassword(tfPassword.getText());
            profesor.setApellidoPaterno(tfApPaterno.getText());
            profesor.setApellidoMaterno(tfApMaterno.getText());
            profesor.setFechaNacimiento(dpFechaNacimiento.getValue().toString());
            profesor.setFechaContratacion(dpFechaContratacion.getValue().toString());
            Rol rolSeleccion = cbRol.getSelectionModel().getSelectedItem();
            profesor.setIdRol(rolSeleccion.getIdRol());

            if (profesorEdicion == null) {
                registrarProfesor(profesor);
            } else {
                System.out.println("ID:" + profesorEdicion.getIdProfesor());
                profesor.setIdProfesor(profesorEdicion.getIdProfesor());
                editarProfesor(profesor);
            }

        }

    }

    @FXML
    private void clicBtnCancelar(ActionEvent event) {
        cerrarVentana();
    }

    private void cargarRoles() {
        roles = FXCollections.observableArrayList();

        HashMap<String, Object> respuesta = CatalogoImp.obtenerRolesSistema();
        boolean error = (boolean) respuesta.get(Constantes.KEY_ERROR);

        if (!error) {
            List<Rol> listaRoles = (List<Rol>) respuesta.get(Constantes.KEY_LISTA);
            roles.addAll(listaRoles);
            cbRol.setItems(roles);
        } else {
            String mensaje = (String) respuesta.get(Constantes.KEY_MENSAJE);
            Utilidades.mostrarAlertaSimple("Error al cargar roles", mensaje, Alert.AlertType.ERROR);
        }
    }

    private void cerrarVentana() {

        Stage escenario = (Stage) tfNombre.getScene().getWindow();
        escenario.close();
        //((Stage) tfNombre.getScene().getWindow()).close();
    }

    private boolean sonCamposValidos() {
        //TODO validar todos los campos
        return true;
    }

    private void registrarProfesor(Profesor profesor) {
        Respuesta respuesta = ProfesorImp.registrar(profesor);
        if (!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Profesor(a) registrado", "El profesor " + profesor.getNombre() + " ha sido guardada correctamente.", Alert.AlertType.INFORMATION);
            observador.notificarOperacionExitosa("Registro:", profesor.getNombre());
            cerrarVentana();
        } else {
            Utilidades.mostrarAlertaSimple("Error al registrar", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }

    }

    private void editarProfesor(Profesor profesor) {
        Respuesta respuesta = ProfesorImp.editar(profesor);
        if (!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Profesor(a) modificado exitosamente. ", "Profesor(a) " + profesor.getNombre() + " modificado correctamente.", Alert.AlertType.INFORMATION);
            observador.notificarOperacionExitosa("Modificación", profesor.getNombre());
            cerrarVentana();
        } else {
            Utilidades.mostrarAlertaSimple("Error al modificar", "No se pudo modificar el profesor(a)", Alert.AlertType.ERROR);
        }
    }

    private int obtenerPosicionRol(int idRol) {
        for (int i = 0; i < roles.size(); i++) {
            if (roles.get(i).getIdRol() == idRol) {
                return i;
            }
        }

        return -1;
    }

}
