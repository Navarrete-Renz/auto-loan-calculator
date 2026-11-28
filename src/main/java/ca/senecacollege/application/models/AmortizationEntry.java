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

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class AmortizationEntry {
    private IntegerProperty month;
    private DoubleProperty principal;
    private DoubleProperty interest;
    private DoubleProperty balance;

    public AmortizationEntry(Integer month, Double principal, Double interest, Double balance) {
        this.month = new SimpleIntegerProperty(month);
        this.principal = new SimpleDoubleProperty(principal);
        this.interest = new SimpleDoubleProperty(interest);
        this.balance = new SimpleDoubleProperty(balance);
    }

    public Integer getMonth() {
        return month.get();
    }

    public void setMonth(Integer month) {
        this.month.set(month);
    }

    public IntegerProperty monthProperty() {
        return month;
    }

    public Double getPrincipal() {
        return principal.get();
    }

    public void setPrincipal(Double principal) {
        this.principal.set(principal);
    }

    public DoubleProperty principalProperty() {
        return principal;
    }

    public Double getInterest() {
        return interest.get();
    }

    public void setInterest(Double interest) {
        this.interest.set(interest);
    }

    public DoubleProperty interestProperty() {
        return interest;
    }

    public Double getBalance() {
        return balance.get();
    }

    public void setBalance(Double balance) {
        this.balance.set(balance);
    }

    public DoubleProperty balanceProperty() {
        return balance;
    }

    @Override
    public String toString() {
        return "AmortizationEntry{" +
                "month=" + month +
                ", principal=" + principal +
                ", interest=" + interest +
                ", balance=" + balance +
                '}';
    }
}