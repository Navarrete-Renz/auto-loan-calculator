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
package ca.senecacollege.application.repository;

import ca.senecacollege.application.models.Customer;
import ca.senecacollege.application.models.Loan;
import javafx.collections.ObservableList;

import java.util.List;

public interface ILoanRepository {
    /**
     * Retrieves all loans associated with a given customer.
     * @param customer The customer whose loans are to be retrieved.
     * @return An ObservableList containing all loans associated with the specified customer.
     */
    ObservableList<Loan> getAllLoans(Customer customer);

    /**
     * Saves a loan to the repository.
     * @param loan The loan to be saved.
     */
    void saveLoan(Loan loan);
}
