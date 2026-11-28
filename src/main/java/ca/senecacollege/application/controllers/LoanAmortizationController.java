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

import ca.senecacollege.application.models.AmortizationEntry;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.List;

public class LoanAmortizationController {

    @FXML
    private TableView<AmortizationEntry> amortization_table;

    @FXML
    private TableColumn<AmortizationEntry, Double> balance_col;

    @FXML
    private TableColumn<AmortizationEntry, Double> interest_col;

    @FXML
    private TableColumn<AmortizationEntry, Integer> paymentNum_col;

    @FXML
    private TableColumn<AmortizationEntry, Double> principal_col;

    public void setEntries(ObservableList<AmortizationEntry> entries) {
        amortization_table.setItems(entries);
    }

    public void initialize() {
        paymentNum_col.setCellValueFactory(data ->
                data.getValue().monthProperty().asObject()
        );
        interest_col.setCellValueFactory(data ->
                data.getValue().interestProperty().asObject()
        );
        principal_col.setCellValueFactory(data ->
                data.getValue().principalProperty().asObject()
        );
        balance_col.setCellValueFactory(data ->
                data.getValue().balanceProperty().asObject()
        );

        formatEntries(principal_col);
        formatEntries(interest_col);
        formatEntries(balance_col);
    }

    public void formatEntries(TableColumn<AmortizationEntry, Double> column) {
        column.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("%.2f", item));
                }
            }
        });
    }

}
