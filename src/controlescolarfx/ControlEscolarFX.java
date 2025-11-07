package controlescolarfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Lenovo
 */
public class ControlEscolarFX extends Application {

    @Override
    public void start(Stage loginStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("view/FXMLLoginView.fxml"));
        Scene loginScene = new Scene(root, 1080, 720);
        loginStage.setTitle("Control escolar - Inicio de sesión");
        loginStage.setResizable(false);
        loginStage.setScene(loginScene);
        loginStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
