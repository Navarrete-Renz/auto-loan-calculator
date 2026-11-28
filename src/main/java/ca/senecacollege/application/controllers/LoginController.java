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

import ca.senecacollege.application.models.User;
import ca.senecacollege.application.services.IUserService;
import ca.senecacollege.application.util.SceneLoader;
import com.google.inject.Inject;
import com.google.inject.Injector;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private PasswordField password_txtF;

    @FXML
    private TextField username_txtF;

    private final Injector _injector;
    private final Stage _primaryStage;
    private final IUserService _userService;

    /**
     * Constructor for LoginController
     * @param primaryStage The primary stage of the application
     * @param userService The user service for validating login credentials
     * @param injector The injector for dependency injection
     */
    @Inject
    public LoginController(Stage primaryStage, IUserService userService, Injector injector) {
        _primaryStage = primaryStage;
        _userService = userService;
        _injector = injector;
    }

    /**
     * Handles the click event on the register link.
     * This method loads the signup scene.
     * @param event The action event triggered by the register link
     */
    @FXML
    void onClickRegisterLink(ActionEvent event) {
        SceneLoader.loadScene(
                "signup-view.fxml",
                "Register",
                _primaryStage,
                _injector
        );
    }

    /**
     * Handles the click event on the sign-in button.
     * This method validates the login credentials and loads the homepage scene if valid.
     * @param event The action event triggered by the sign-in button
     */
    @FXML
    void onClickSignInButton(ActionEvent event) {
        User validUser = _userService.validateLogin(username_txtF.getText(), password_txtF.getText());
        if (validUser != null) {
            SceneLoader.loadScene(
                    "homepage-view.fxml",
                    "Loan Calculator",
                    _primaryStage,
                    _injector
            );
            _userService.setLoggedInUser(validUser);
        }
        else {
            SceneLoader.showAlert("Invalid username or password");
        }
    }

}
