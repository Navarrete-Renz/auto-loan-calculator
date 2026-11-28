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
package ca.senecacollege.application.controllers;

import ca.senecacollege.application.services.IUserService;
import ca.senecacollege.application.util.SceneLoader;
import com.google.inject.Inject;
import com.google.inject.Injector;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;

public class SignupController {

    @FXML
    private TextField city_txtF;

    @FXML
    private TextField email_txtF;

    @FXML
    private TextField name_txtF;

    @FXML
    private BorderPane password_checkBox;

    @FXML
    private PasswordField password2_txtF;

    @FXML
    private PasswordField password_txtF;

    @FXML
    private TextField phone_txtF;

    @FXML
    private ComboBox<String> province_combo;

    @FXML
    private TextField username_txtF;

    private final IUserService _userService;
    private final Injector _injector;
    private final Stage _primaryStage;

    /**
     * Initializes the SignupController.
     * @param primaryStage The primary stage
     * @param userService The user service
     * @param injector The injector
     */
    @Inject
    public SignupController(Stage primaryStage, IUserService userService, Injector injector) {
        _userService = userService;
        _primaryStage = primaryStage;
        _injector = injector;
    }

    /**
     * Handles the cancel button click event.
     * Loads the homepage scene.
     * @param event The action event triggered by the Cancel button
     */
    @FXML
    void onClickCancelBtn(ActionEvent event) {
        SceneLoader.loadScene(
                "homepage-view.fxml",
                "Loan Calculator",
                _primaryStage,
                _injector
        );
    }

    /**
     * Handles the register button click event.
     * This method validates the user data and registers the user.
     * If validation is successful, it loads the login scene.
     * If validation fails, it displays an alert with the validation errors.
     * @param event The action event triggered by the Continue button
     */
    @FXML
    void onClickRegisterBtn(ActionEvent event) {
        // Validate user data and register user
        List<String> errors = _userService.registerUser(
                username_txtF.getText().trim(),
                password_txtF.getText().trim(),
                password2_txtF.getText().trim(),
                email_txtF.getText().trim(),
                name_txtF.getText().trim(),
                phone_txtF.getText().trim(),
                city_txtF.getText().trim(),
                province_combo.getSelectionModel().getSelectedItem()
        );

        // Display errors or load login scene
        if (errors.isEmpty()) {
            SceneLoader.loadScene(
                    "login-view.fxml",
                    "Loan Calculator",
                    _primaryStage,
                    _injector
            );
        } else {
            String errorMsg = String.join("\n", errors);
            SceneLoader.showAlert(errorMsg);
        }
    }
}