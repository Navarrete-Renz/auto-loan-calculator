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
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class LoanRepository implements ILoanRepository {
    /**
     * The list of loans.
     */
    private ObservableList<Loan> loans = FXCollections.observableArrayList(
            loan -> new Observable[] {
                    loan.downPaymentProperty(),
                    loan.interestRateProperty(),
                    loan.durationProperty(),
                    loan.frequencyProperty(),
                    loan.customerProperty(),
                    loan.vehicleProperty()
            }
    );

    /**
     * {@inheritDoc}
     */
    @Override
    public ObservableList<Loan> getAllLoans(Customer customer) {
        return customer != null ? loans.filtered(loan -> loan.getCustomer().equals(customer)) : null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void saveLoan(Loan loan) {
        loans.add(loan);
    }
}
