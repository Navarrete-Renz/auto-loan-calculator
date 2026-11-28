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

import ca.senecacollege.application.models.Customer;

import java.util.List;

public interface ICustomerService {
    /**
     * Creates a validated customer
     * @param name The name of the customer
     * @param phone The phone number of the customer
     * @param city The city of the customer
     * @param province The province of the customer
     * @return The validated customer
     */
    public Customer createValidatedCustomer(String name, String phone, String city, String province);

    /**
     * Validates the customer data
     * This method checks each field of the customer data for errors.
     * @param name The name of the customer
     * @param phone The phone number of the customer
     * @param city The city of the customer
     * @param province The province of the customer
     * @return A list of errors that occurred during validation,
     * or an empty list if no errors occurred
     */
    public List<String> validateCustomer(String name, String phone, String city, String province);
}
