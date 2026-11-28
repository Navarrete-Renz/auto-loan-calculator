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

import ca.senecacollege.application.apd_workshop03.HelloApplication;
import ca.senecacollege.application.models.*;
import ca.senecacollege.application.services.IAmortizationService;
import ca.senecacollege.application.services.ILoanService;
import ca.senecacollege.application.services.IUserService;
import ca.senecacollege.application.util.SceneLoader;
import ca.senecacollege.application.util.SliderTextFieldBinder;
import com.google.inject.Inject;
import com.google.inject.Injector;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Objects;

import static ca.senecacollege.application.models.PaymentFrequency.*;
import static ca.senecacollege.application.models.Vehicle.MAX_VEHICLE_COST;
import static ca.senecacollege.application.models.VehicleAge.NEW;
import static ca.senecacollege.application.models.VehicleAge.USED;
import static ca.senecacollege.application.models.VehicleType.*;

public class HomepageController {

    @FXML
    private Slider downPay_slider;

    @FXML
    private TextField downPay_txtF;

    @FXML
    private TextField duration_txtF;

    @FXML
    private Label duration_lbl;

    @FXML
    private Slider duration_slider;

    @FXML
    private Label frequency_lbl;

    @FXML
    private Label frequencyTotal_lbl;

    @FXML
    private ComboBox<PaymentFrequency> frequency_combo;

    @FXML
    private Label interestTotal_lbl;

    @FXML
    private ComboBox<Double> interest_combo;

    @FXML
    private Button login_btn;

    @FXML
    private ListView<Loan> loans_listView;

    @FXML
    private Hyperlink register_link;

    @FXML
    private Label signIn_lbl;

    @FXML
    private ToggleGroup vehicleAge_group;

    @FXML
    private Slider vehicleCost_slider;

    @FXML
    private TextField vehicleCost_txtF;

    @FXML
    private ToggleGroup vehicleType_group;

    @FXML
    private Button saveLoan_btn;

    @FXML
    private Label loanTotal_lbl;

    private final Injector _injector;
    private final Stage _primaryStage;
    private final IUserService _userService;
    private final ILoanService _loanService;
    private final IAmortizationService _amortizationService;
    private final ChangeListener<User> loginStatusListener = (
            observable, oldValue, newValue) -> updateLoginStatus(newValue);

    private Loan currentLoan;

    @Inject
    public HomepageController(Stage primaryStage, IUserService userService, ILoanService loanService,
                              IAmortizationService amortizationService, Injector injector) {
        _primaryStage = primaryStage;
        _userService = userService;
        _loanService = loanService;
        _amortizationService = amortizationService;
        _injector = injector;
    }

    private static final NumberFormat CURRENCY = NumberFormat.getCurrencyInstance();
    private static final NumberFormat PERCENT = NumberFormat.getPercentInstance();

    @FXML
    void initialize() {
        // Initialize loan and vehicle
        currentLoan = _loanService.getCurrentLoan();
        Vehicle currentVehicle = _loanService.getCurrentVehicle();

        // Check if user is logged in
        updateLoginStatus(_userService.getLoggedInUser());

        // set max value label for vehicle cost and down payment sliders
        vehicleCost_slider.setMax(MAX_VEHICLE_COST);
        vehicleCost_slider.setMajorTickUnit(MAX_VEHICLE_COST);
        downPay_slider.setMax(MAX_VEHICLE_COST);
        downPay_slider.setMajorTickUnit(MAX_VEHICLE_COST);

        // initializing interest rate combo
        PERCENT.setMaximumFractionDigits(2);
        PERCENT.setMinimumFractionDigits(2);
        interest_combo.getItems().addAll(0.99, 1.99, 2.99);

        // initializing frequency combo
        frequency_combo.getItems().addAll(WEEKLY, BI_WEEKLY, MONTHLY);

        // radio group listener
        vehicleType_group.selectedToggleProperty().addListener(((observable, oldValue, newValue) -> {
            if (newValue == null) {
                currentVehicle.setType(null);
                return;
            }
            for (Toggle toggle: vehicleType_group.getToggles()) {
                String selectedVehicleType = ((RadioButton)newValue).getText();
                if (Objects.equals(selectedVehicleType, CAR.getType())) {
                    currentVehicle.setType(CAR);
                    return;
                }
                else if (Objects.equals(selectedVehicleType, TRUCK.getType())) {
                    currentVehicle.setType(TRUCK);
                    return;
                }
                else if (Objects.equals(selectedVehicleType, FAMILY_VAN.getType())) {
                    currentVehicle.setType(FAMILY_VAN);
                    return;
                }
            }
        }));
        vehicleAge_group.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                currentVehicle.setAge(null);
                return;
            }
            for (Toggle toggle: vehicleAge_group.getToggles()) {
                String selectedVehicleAge = ((RadioButton)newValue).getText();
                if (Objects.equals(selectedVehicleAge, "New")) {
                    currentVehicle.setAge(NEW);
                    return;
                }
                else if (Objects.equals(selectedVehicleAge, "Used")) {
                    currentVehicle.setAge(USED);
                    return;
                }
            }
        });

        // Synchronize slider and text field values for vehicle cost
        SliderTextFieldBinder.syncSliderTextField(
                vehicleCost_slider, vehicleCost_txtF, currentVehicle.priceProperty()
        );
        // Synchronize slider and text field values for down payment
        SliderTextFieldBinder.syncSliderTextField(
                downPay_slider, downPay_txtF, currentLoan.downPaymentProperty()
        );
        // Synchronize slider and text field values for duration
        SliderTextFieldBinder.syncSliderTextField(
                duration_slider, duration_txtF, currentLoan.durationProperty()
        );
        currentLoan.durationProperty().addListener((observable, oldValue, newValue) -> {
            duration_lbl.setText(newValue.toString());
        });

        // Synchronize combo box values for interest rate and frequency
        interest_combo.getEditor().textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                Double interestRate = Double.parseDouble(newValue) / 100;
                currentLoan.setInterestRate(interestRate);
            } catch (NumberFormatException e) {
                interest_combo.getEditor().clear();
            }
        });
        frequency_combo.valueProperty().bindBidirectional(currentLoan.frequencyProperty());

        // Max value tick label updates with vehicle cost input
        currentVehicle.priceProperty().addListener((observable, oldValue, newValue) -> {
            vehicleCost_txtF.setText(CURRENCY.format(newValue));
            if (newValue.doubleValue() == 0) {
                downPay_slider.setMax(MAX_VEHICLE_COST);
                downPay_slider.setMajorTickUnit(MAX_VEHICLE_COST);
                downPay_txtF.setText(CURRENCY.format(newValue));
            }
            else {
                downPay_slider.setMax(newValue.doubleValue());
                downPay_slider.setMajorTickUnit(newValue.doubleValue());
            }
        });

        // Format down payment text field
        currentLoan.downPaymentProperty().addListener((observable, oldValue, newValue) -> {
            downPay_txtF.setText(CURRENCY.format(newValue));
        });

        // format each combo cell
        interest_combo.setCellFactory(combo -> new ListCell<Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                }
                else {
                    setText(PERCENT.format((item / 100)));
                }
            }
        });

        // Format frequency combo cell
        frequency_combo.setCellFactory(combo -> new ListCell<PaymentFrequency>() {
            @Override
            protected void updateItem(PaymentFrequency item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                }
                else {
                    setText(item.getFrequency());
                }
            }
        });

        // dynamic frequency label
        frequency_combo.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    frequency_lbl.setText(newValue.getFrequency() + " payment");
        });

        // sign-in label listener
        _userService.getLoggedInUserProperty().addListener(loginStatusListener);

        // loan listeners
        currentVehicle.priceProperty().addListener((observable, oldValue, newValue) -> calculateLoan());
        currentLoan.downPaymentProperty().addListener((observable, oldValue, newValue) -> calculateLoan());
        currentLoan.interestRateProperty().addListener((observable, oldValue, newValue) -> calculateLoan());
        currentLoan.durationProperty().addListener((observable, oldValue, newValue) -> calculateLoan());
        currentLoan.frequencyProperty().addListener((observable, oldValue, newValue) -> calculateLoan());

        // List view listener for form reload or amortization schedule view
        loans_listView.setOnMouseClicked(event -> {
            Loan selected = loans_listView.getSelectionModel().getSelectedItem();
            if (selected == null) {return;}

            if (event.getClickCount() == 1) {
                // Reload loan form
                _loanService.reloadCurrentLoan(selected);
                String typeString = selected.getVehicle().getType().getType();
                String ageString = selected.getVehicle().getAge().toString();
                Double interestRate = selected.getInterestRate();

                reloadToggleSelection(vehicleType_group, typeString);
                reloadToggleSelection(vehicleAge_group, ageString);
                interest_combo.getEditor().setText(String.format("%.2f", interestRate * 100));
//                System.out.println("Loan Reloaded:" + currentLoan);
            }
            else if (event.getClickCount() == 2) {
                // view amortization schedule
                ObservableList<AmortizationEntry> entriesObservable = FXCollections.observableArrayList(
                        _amortizationService.generateSchedule(selected)
                );
                showSchedule(entriesObservable);
            }
        });

    }

    /**
     * Reloads the selected radio button in the toggle group.
     * @param toggleGroup The toggle group to reload the selection in
     * @param value The value to match against the radio button text
     */
    private void reloadToggleSelection(ToggleGroup toggleGroup, String value) {
        for (Toggle toggle : toggleGroup.getToggles()) {
            RadioButton radioButton = (RadioButton) toggle;

            if (radioButton.getText().equalsIgnoreCase(value)) {
                toggleGroup.selectToggle(radioButton);
                break;
            }
        }
    }

    /**
     * Shows the amortization schedule view.
     * @param entries The amortization schedule entries to display
     */
    private void showSchedule(ObservableList<AmortizationEntry> entries) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("amortization-view.fxml"));
            loader.setControllerFactory(_injector::getInstance);
            Parent root = loader.load();

            LoanAmortizationController controller = loader.getController();
            controller.setEntries(entries);

            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Amortization Schedule");
            stage.setScene(scene);
            stage.show();
        }
        catch (IOException e) {
            SceneLoader.showAlert("Error: " + e.getMessage());
        }
    }

    /**
     * Retrieves loan calculations and updates the loan total labels.
     * If there are validation errors, the total labels are set to 0.
     */
    private void calculateLoan() {
        List<String> errors = _loanService.validateLoan();
        if (errors.isEmpty()) {
            frequencyTotal_lbl.setText(
                    CURRENCY.format(_loanService.getPaymentAmount(currentLoan)));
            interestTotal_lbl.setText(
                    CURRENCY.format(_loanService.getTotalInterest(currentLoan)));
            loanTotal_lbl.setText(
                    CURRENCY.format(_loanService.getTotalLoan(currentLoan)));
        }
        else {
            frequencyTotal_lbl.setText("$0.00");
            interestTotal_lbl.setText("$0.00");
            loanTotal_lbl.setText("$0.00");
        }
    }

    /**
     * Updates the sign-in button based on the user's login status.
     * @param user The current user
     */
    private void updateLoginStatus(User user) {
        resetForm();
        loans_listView.setItems(null);
        if (user != null) {
            saveLoan_btn.setDisable(false);
            signIn_lbl.setText("Select a loan to reload values\nDouble click to view Amortization Schedule");
            login_btn.setText("Sign Out");
            register_link.setVisible(false);
            loans_listView.setItems(_loanService.loadSavedLoans(user));
        }
        else {
            saveLoan_btn.setDisable(true);
            signIn_lbl.setText("*Sign in to save loans");
            login_btn.setText("Sign In");
            register_link.setVisible(true);
        }
    }

    /**
     * Handles the click event on the clear button.
     * This method clears all input fields.
     * @param event The action event triggered by the clear button
     */
    @FXML
    void onClickClearButton(ActionEvent event) {
        resetForm();
//        System.out.println("Loan Cleared:" + currentLoan);
    }

    /**
     * Resets the form to a default state.
     */
    public void resetForm() {
        vehicleType_group.selectToggle(null);
        vehicleAge_group.selectToggle(null);
        interest_combo.getEditor().setText("0.00");
        _loanService.resetCurrentLoan();
    }

    /**
     * Handles the click event on the login button.
     * This method loads the login scene.
     * @param event The action event triggered by the login button
     */
    @FXML
    void onClickLoginButton(ActionEvent event) {
        if (_userService.getLoggedInUser() != null) {
            _userService.logout();
        }
        else {
            _userService.getLoggedInUserProperty().removeListener(loginStatusListener);
            SceneLoader.loadScene(
                    "login-view.fxml",
                    "Login",
                    _primaryStage,
                    _injector
            );
        }
    }

    /**
     * Handles the click event on the register link.
     * This method loads the signup scene.
     * @param event The action event triggered by the register link
     */
    @FXML
    void onClickRegisterLink(ActionEvent event) {
        _userService.getLoggedInUserProperty().removeListener(loginStatusListener);
        SceneLoader.loadScene(
                "signup-view.fxml",
                "Register",
                _primaryStage,
                _injector
        );
    }

    /**
     * Handles the click event on the save button.
     * This method saves the user's input and displays the results in the list view.
     * @param event The action event triggered by the save button
     */
    @FXML
    void onClickSaveButton(ActionEvent event) {
        List<String> errors = _loanService.saveLoan(_userService.getLoggedInUser());

        if (!errors.isEmpty()) {
            String errorMsg = String.join("\n", errors);
            SceneLoader.showAlert(errorMsg);
        }
    }
}