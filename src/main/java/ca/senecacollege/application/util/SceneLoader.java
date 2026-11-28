/**********************************************
 Workshop #03
 Course:<APD545> - Term S
 Last Name:<Navarrete>
 First Name:<Renz>
 ID:<121702237>
 Section:<NCC>
 This assignment represents my own work in accordance with Seneca Academic Policy.
 Signature: RN
 Date:<2026-06-25>
 **********************************************/
package ca.senecacollege.application.util;

import ca.senecacollege.application.apd_workshop03.HelloApplication;
import com.google.inject.Injector;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneLoader {
    /**
     * Loads a FXML scene and sets the title and stage.
     * This method uses Guice to inject controllers into the scene.
     * @param fxmlFile The FXML file to load
     * @param title The title of the stage
     * @param primaryStage The primary stage to set the scene on
     * @param injector The injector to use for controller injection
     */
    public static void loadScene(String fxmlFile, String title, Stage primaryStage, Injector injector) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
            loader.setControllerFactory(injector::getInstance);
            Scene scene = new Scene(loader.load());
            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
        } catch (IOException e) {
            showAlert("Error: " + e.getMessage());
        }
    }

    /**
     * Shows an alert with the given message.
     * @param message The message to display in the alert
     */
    public static void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
