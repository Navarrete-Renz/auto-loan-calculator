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
package ca.senecacollege.application.services;

import ca.senecacollege.application.models.*;
import javafx.collections.ObservableList;

import java.util.List;

public interface ILoanService {

    /**
     * Gets the current loan
     * @return The current loan
     */
    Loan getCurrentLoan();

    /**
     * Gets the current vehicle
     * @return The current vehicle
     */
    Vehicle getCurrentVehicle();

    /**
     * Validates the loan data
     * This method validates both the vehicle and the loan data.
     * @return A list of errors that occurred during validation,
     * or an empty list if no errors occurred
     */
    public List<String> validateLoan();

    /**
     * Saves the loan to the repository if the validation is successful
     * @param user The user who is saving the loan
     * @return A list of errors that occurred during saving,
     * or an empty list if no errors occurred
     */
    public List<String> saveLoan(User user);

    /**
     * Loads the saved loans for the given user
     * @param user The user whose saved loans are being loaded
     * @return An observable list of loans that the user has saved
     */
    public ObservableList<Loan> loadSavedLoans(User user);

    /**
     * Resets the current loan to its default state
     */
    public void resetCurrentLoan();

    /**
     * Reloads the current loan with the given loan
     * @param selected The loan to reload the current loan with
     */
    public void reloadCurrentLoan(Loan selected);

    /**
     * Gets the periodic payment amount for the given loan
     * @param loan The loan to get the payment amount for
     * @return The payment amount for the loan per period
     */
    public double getPaymentAmount(Loan loan);

    /**
     * Gets the total interest for the given loan
     * @param loan The loan to get the total interest for
     * @return The total interest for the loan
     */
    public double getTotalInterest(Loan loan);

    /**
     * Gets the total loan amount for the given loan
     * @param loan The loan to get the total loan amount for
     * @return The total loan amount for the loan
     */
    public double getTotalLoan(Loan loan);
}
