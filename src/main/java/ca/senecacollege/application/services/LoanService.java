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

import ca.senecacollege.application.calculations.LoanCalculation;
import ca.senecacollege.application.models.*;
import ca.senecacollege.application.repository.ILoanRepository;
import ca.senecacollege.application.util.ValidationHelper;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class LoanService implements ILoanService{
    private final ILoanRepository _loanRepository;
    private final IVehicleService _vehicleService;
    private final LoanCalculation _loanCalculation;
    private ObjectProperty<Loan> _loan;

    /**
     * Constructor for LoanService
     * @param loanRepository The repository for loan data
     * @param vehicleService The service for vehicle data
     */
    @Inject
    public LoanService(ILoanRepository loanRepository, LoanCalculation loanCalculation, IVehicleService vehicleService) {
        _loanRepository = loanRepository;
        _vehicleService = vehicleService;
        _loanCalculation = loanCalculation;
        _loan =  new SimpleObjectProperty<>(
                new Loan(0.0, 0.0, 12, PaymentFrequency.MONTHLY,
                        null, new Vehicle(null, null, 0.0))
        );
    }

    /**
     * {@inheritDoc}}
     */
    @Override
    public Loan getCurrentLoan() {
        return _loan.get();
    }

    /**
     * {@inheritDoc}}
     */
    @Override
    public Vehicle getCurrentVehicle() {
        return _loan.get().getVehicle();
    }

    /**
     * {@inheritDoc}}
     */
    @Override
    public List<String> validateLoan() {
        Loan loan = _loan.get();
        List<String> errors = new ArrayList<>();
        // Collect vehicle errors
        errors.addAll(_vehicleService.validateVehicle(loan.getVehicle()));

        // Collect down payment errors
        String downPaymentError = ValidationHelper.validateNumber(
                loan.getDownPayment(), 0.0, loan.getVehicle().getPrice(), false, "Down payment"
        );
        if (downPaymentError != null) errors.add(downPaymentError);

        // Collect interest rate errors
        String interestRateError = ValidationHelper.validateNumber(
                loan.getInterestRate(), 0.0, 100.0, false, "Interest rate"
        );
        if (interestRateError != null) errors.add(interestRateError);

        // Collect loan term errors
        String loanTermError = ValidationHelper.validateNumber(
                loan.getDuration(), 12, 96, false, "Loan term"
        );
        if (loanTermError != null) errors.add(loanTermError);

        // Collect payment frequency errors
        String frequencyError = ValidationHelper.validateNotEmpty(
                loan.getFrequency(), "Payment frequency");
        if (frequencyError != null) errors.add(frequencyError);

        return errors;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> saveLoan(User user) {
        Loan loan = _loan.get();
        Vehicle vehicle = loan.getVehicle();
        List<String> errors = new ArrayList<>(validateLoan());
        if (errors.isEmpty()) {
            Loan validLoan = new Loan(
                loan.getDownPayment(),
                loan.getInterestRate(),
                loan.getDuration(),
                loan.getFrequency(),
                user.getCustomerProfile(),
                    new Vehicle(vehicle.getType(), vehicle.getAge(), vehicle.getPrice())
            );

            _loanRepository.saveLoan(validLoan);
        }
        return errors;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ObservableList<Loan> loadSavedLoans(User user) {
        return _loanRepository.getAllLoans(user.getCustomerProfile());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resetCurrentLoan() {
        _loan.get().setDownPayment(0.0);
        _loan.get().setInterestRate(0.0);
        _loan.get().setDuration(12);
        _loan.get().setFrequency(PaymentFrequency.MONTHLY);
        Vehicle vehicle = _loan.get().getVehicle();
        vehicle.setType(null);
        vehicle.setAge(null);
        vehicle.setPrice(0.0);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reloadCurrentLoan(Loan selected) {
        _loan.get().setDownPayment(selected.getDownPayment());
        _loan.get().setInterestRate(selected.getInterestRate());
        _loan.get().setDuration(selected.getDuration());
        _loan.get().setFrequency(selected.getFrequency());

        Vehicle vehicle = _loan.get().getVehicle();
        vehicle.setType(selected.getVehicle().getType());
        vehicle.setAge(selected.getVehicle().getAge());
        vehicle.setPrice(selected.getVehicle().getPrice());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getPaymentAmount(Loan loan) {
        return _loanCalculation.calculatePaymentAmount(loan);
    }

    /**
    * {@inheritDoc}
    */
    @Override
    public double getTotalInterest(Loan loan) {
        return _loanCalculation.calculateTotalInterest(loan);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getTotalLoan(Loan loan) {
        return _loanCalculation.calculateTotalLoan(loan);
    }
}