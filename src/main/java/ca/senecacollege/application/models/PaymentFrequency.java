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

public enum PaymentFrequency {
    WEEKLY("Weekly", 52),
    BI_WEEKLY("Bi-weekly", 26),
    MONTHLY("Monthly", 12);

    private final String frequency;
    private final int paymentPerYear;

    PaymentFrequency(String frequency, int paymentPerYear) {
        this.frequency = frequency;
        this.paymentPerYear = paymentPerYear;
    }

    public String getFrequency() {
        return frequency;
    }
    public int getPaymentPerYear() {
        return paymentPerYear;
    }
}
