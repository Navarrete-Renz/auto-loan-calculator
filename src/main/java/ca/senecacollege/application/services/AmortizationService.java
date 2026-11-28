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

import ca.senecacollege.application.models.AmortizationEntry;
import ca.senecacollege.application.models.Loan;
import com.google.inject.Inject;

import java.util.ArrayList;
import java.util.List;

public class AmortizationService implements IAmortizationService {
    private final ILoanService _loanService;

    /**
     * Constructs an AmortizationService with the specified loan service.
     * @param loanService The loan service to be used for amortization calculations.
     */
    @Inject
    public AmortizationService(ILoanService loanService) {
        this._loanService = loanService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<AmortizationEntry> generateSchedule(Loan loan) {
        List<AmortizationEntry> entries = new ArrayList<>();
        double balance = loan.getVehicle().getPrice() - loan.getDownPayment();
        double paymentsPerYear = loan.getFrequency().getPaymentPerYear();
        double rate = loan.getInterestRate() / paymentsPerYear;
        double numPayments = ((double) loan.getDuration() / 12) * paymentsPerYear;
        double payment = _loanService.getPaymentAmount(loan);

        for (int i = 1; i <= numPayments; i++) {
            double interest = balance * rate;
            double principal = payment - interest;
            balance -= principal;

            entries.add(new AmortizationEntry(i, principal, interest, balance));
        }
        return entries;
    }}
