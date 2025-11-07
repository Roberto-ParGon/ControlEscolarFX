package controlescolarfx.controller;

import controlescolarfx.dominio.InicioSesionImp;
import controlescolarfx.dto.RespuestaInicioSesion;
import controlescolarfx.pojo.Profesor;
import controlescolarfx.utilidad.Utilidades;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.scene.control.Alert;

public class LoginController {

    @FXML
    private TextField personalNumberField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {
        errorLabel.setVisible(false);
    }
    
    @FXML
    protected void handleLoginButtonAction(ActionEvent event) {
        String personalNumber = personalNumberField.getText();
        String password = passwordField.getText();
        if (!personalNumber.isEmpty() || !password.isEmpty()) {
            if (authenticateUser(personalNumber, password)) {
                        RespuestaInicioSesion respuesta = InicioSesionImp.verificarCredenciales(personalNumber, password);

                Utilidades.mostrarAlertaSimple("Credenciales correctas", "Bienvenido al sistema de Control Escolar", Alert.AlertType.INFORMATION);
                navigateToMainView(respuesta.getProfesor());
            } else {
                showError("Número de personal o contraseña incorrectos.");
            }

        } else {
            showError("El número de personal y la \ncontraseña no pueden estar vacíos.");
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }

    private boolean authenticateUser(String personalNumber, String password) {
        RespuestaInicioSesion respuesta = InicioSesionImp.verificarCredenciales(personalNumber, password);
        /*
        if(!respuesta.isError()){
            Utilidades.mostrarAlertaSimple("Credenciales correctas", "Bienvenido" + respuesta.getProfesor(), Alert.AlertType.INFORMATION)
            navigateToMainView();
        }else{
            Utilidades.mostrarAlertaSimple("Credenciales Incorrectas", respuesta.getMensaje(), AlertAlertType.ERROR)
        }
         */
        return !respuesta.isError();
    }

    private void navigateToMainView(Profesor profesor) {
        try {
            errorLabel.setVisible(false);
            FXMLLoader cargador = new FXMLLoader(getClass().getResource("/controlescolarfx/view/FXMLMainView.fxml"));
            Parent mainViewParent = cargador.load();
            MainController controlador = cargador.getController();
            controlador.setProfessorData(profesor);
            Scene mainViewScene = new Scene(mainViewParent);
            Stage mainStage = new Stage();
            mainStage.setTitle("Control Escolar — Menú Principal");
            mainStage.setScene(mainViewScene);
            mainStage.show();
            Stage loginStage = (Stage) personalNumberField.getScene().getWindow();
            loginStage.close();
        } catch (IOException e) {
            showError("Error al cargar la vista principal.");
        }
    }
}
