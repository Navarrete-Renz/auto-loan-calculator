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

public class FixedRateLoan implements LoanCalculation {

    /**
     * {@inheritDoc}}
     */
    @Override
    public double calculatePaymentAmount(Loan loan) {
        double principal = loan.getVehicle().getPrice() - loan.getDownPayment();
        double periodicInterest = loan.getInterestRate() / loan.getFrequency().getPaymentPerYear();
        double numPayments = ((double)loan.getDuration() / 12) * loan.getFrequency().getPaymentPerYear();
        if (periodicInterest == 0) {
            return principal / numPayments;
        }
        return (principal * periodicInterest) / (1 - Math.pow(1 + periodicInterest, -numPayments));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double calculateTotalInterest(Loan loan) {
        double principal = loan.getVehicle().getPrice() - loan.getDownPayment();
        return calculateTotalLoan(loan) - principal;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double calculateTotalLoan(Loan loan) {
        double numPayments = ((double)loan.getDuration() / 12) * loan.getFrequency().getPaymentPerYear();
        return calculatePaymentAmount(loan) * numPayments;
    }
}
