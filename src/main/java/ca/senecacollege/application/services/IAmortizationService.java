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

import java.util.List;

public interface IAmortizationService {
    /**
     * Generates an amortization schedule for a given loan.
     * @param loan The loan for which the amortization schedule is to be generated.
     * @return A list of AmortizationEntry objects representing the amortization schedule.
     */
    List<AmortizationEntry> generateSchedule(Loan loan);
}
