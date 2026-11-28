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
import ca.senecacollege.application.util.ValidationHelper;

import java.util.ArrayList;
import java.util.List;

import static ca.senecacollege.application.models.Customer.*;

public class CustomerService implements ICustomerService {
    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> validateCustomer(String name, String phone, String city, String province) {
        List<String> errors = new ArrayList<>();

        // Validate name
        String nameError = ValidationHelper.validateString(
                name, MIN_NAME_LENGTH, MAX_NAME_LENGTH, NAME_REGEX, "Name"
        );
        if (nameError != null) errors.add(nameError);

        // Validate phone
        String phoneError = ValidationHelper.validateString(
                phone, 0, 0, PHONE_REGEX, "Phone"
        );
        if (phoneError != null) errors.add(phoneError);

        // Validate city
        String cityError = ValidationHelper.validateNotEmpty(city, "City");
        if (cityError != null) errors.add(cityError);

        // Validate province
        String provinceError = ValidationHelper.validateNotEmpty(province, "Province");
        if (provinceError != null) errors.add(provinceError);

        return errors;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Customer createValidatedCustomer(String name, String phone, String city, String province) {
        return new Customer(name, phone, city, province);
    }
}
