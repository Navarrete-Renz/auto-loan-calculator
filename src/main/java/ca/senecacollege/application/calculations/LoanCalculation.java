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
package ca.senecacollege.application.calculations;

import ca.senecacollege.application.models.Loan;

public interface LoanCalculation {
    /**
     * Calculates the periodic payment amount for a loan.
     * @param loan The loan to calculate the payment amount for.
     * @return The periodic payment amount for the loan.
     */
    public double calculatePaymentAmount(Loan loan);

    /**
     * Calculates the total interest for a loan.
     * @param loan The loan to calculate the total interest for.
     * @return The total interest for the loan.
     */
    public double calculateTotalInterest(Loan loan);

    /**
     * Calculates the total loan amount for a loan.
     * @param loan The loan to calculate the total loan amount for.
     * @return The total loan amount for the loan.
     */
    public double calculateTotalLoan(Loan loan);
}
