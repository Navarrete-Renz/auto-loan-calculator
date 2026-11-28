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
package ca.senecacollege.application.models;

import javafx.beans.property.*;

public class Loan {
    private DoubleProperty downPayment;
    private DoubleProperty interestRate;
    private IntegerProperty duration;
    private ObjectProperty<PaymentFrequency> frequency;
    private ObjectProperty<Customer> customer;
    public ObjectProperty<Vehicle> vehicle;

    public Loan(Double downPayment, Double interestRate, Integer duration,
                PaymentFrequency frequency, Customer customer, Vehicle vehicle) {
        this.downPayment = new SimpleDoubleProperty(downPayment);
        this.interestRate = new SimpleDoubleProperty(interestRate);
        this.duration = new SimpleIntegerProperty(duration);
        this.frequency = new SimpleObjectProperty<>(frequency);
        this.customer = new SimpleObjectProperty<>(customer);
        this.vehicle = new SimpleObjectProperty<>(vehicle);
    }

    public double getDownPayment() {
        return downPayment.get();
    }

    public DoubleProperty downPaymentProperty() {
        return downPayment;
    }

    public void setDownPayment(double downPayment) {
        this.downPayment.set(downPayment);
    }

    public double getInterestRate() {
        return interestRate.get();
    }

    public DoubleProperty interestRateProperty() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate.set(interestRate);
    }

    public int getDuration() {
        return duration.get();
    }

    public IntegerProperty durationProperty() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration.set(duration);
    }

    public PaymentFrequency getFrequency() {
        return frequency.get();
    }

    public ObjectProperty<PaymentFrequency> frequencyProperty() {
        return frequency;
    }

    public void setFrequency(PaymentFrequency frequency) {
        this.frequency.set(frequency);
    }

    public Customer getCustomer() {
        return customer.get();
    }

    public ObjectProperty<Customer> customerProperty() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer.set(customer);
    }

    public Vehicle getVehicle() {
        return vehicle.get();
    }

    public ObjectProperty<Vehicle> vehicleProperty() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle.set(vehicle);
    }

    @Override
    public String toString() {
        return String.format(
                "%s\n%s : $%.0f\nDown: $%.0f | %.2f%% | %d mo | %s",
                customer.get().getName(),
                vehicle.get().getType(),
                vehicle.get().getPrice(),
                downPayment.get(),
                interestRate.get() * 100,
                duration.get(),
                frequency.get().getFrequency()
        );
    }
}
