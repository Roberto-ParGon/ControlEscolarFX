/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx.controller;

import controlescolarfx.pojo.Profesor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.stage.Modality;

/**
 *
 * @author Lenovo
 */
public class MainController {

    @FXML
    private Label professorNameLabel;

    @FXML
    private Label personalNumberLabel;

    @FXML
    private Label professorRoleLabel;

    private Profesor profesor;

    public void initialize() {
    }

    public void setProfessorData(Profesor profesor) {
        this.profesor = profesor;
        professorRoleLabel.setText("Rol:" + profesor.getRol());
        personalNumberLabel.setText("No. Personal: " + profesor.getNoPersonal());
        professorNameLabel.setText(profesor.getNombre() + " " + profesor.getApellidoPaterno() + " " + profesor.getApellidoMaterno());

    }

    @FXML
    protected void handleLogoutAction(ActionEvent event) {
        try {
            Parent loginParent = FXMLLoader.load(getClass().getResource("/controlescolarfx/view/FXMLLoginView.fxml"));
            Scene loginScene = new Scene(loginParent);
            Stage loginStage = new Stage();
            loginStage.setTitle("Control Escolar - Inicio de Sesión");
            loginStage.setScene(loginScene);
            loginStage.show();

            Stage mainStage = (Stage) professorNameLabel.getScene().getWindow();
            mainStage.close();

        } catch (IOException e) {
        }
    }

    @FXML
    private void handleProfessorAdministration(ActionEvent event) {
        try {
            Parent vista = FXMLLoader.load(getClass().getResource("/controlescolarfx/view/FXMLAdminProfesor.fxml"));
            Scene escena = new Scene(vista);
            
            Stage escenario = new Stage();
            escenario.setScene(escena);
            escenario.setTitle("Administrador de profesores");
            escenario.initModality(Modality.APPLICATION_MODAL);
            escenario.showAndWait();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEditProfessor(ActionEvent event) {
    }

    @FXML
    private void handleDeleteProfessor(ActionEvent event) {
    }
}
