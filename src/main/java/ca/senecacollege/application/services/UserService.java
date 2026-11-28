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
import ca.senecacollege.application.models.User;
import ca.senecacollege.application.repository.IUserRepository;
import ca.senecacollege.application.util.ValidationHelper;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.util.ArrayList;
import java.util.List;

import static ca.senecacollege.application.models.User.*;

public class UserService implements IUserService{
    private final IUserRepository _userRepository;
    private final ICustomerService _customerService;
    private ObjectProperty<User> _loggedInUser = new SimpleObjectProperty<>();

    /**
     * Constructor for UserService
     * @param userRepository The repository for user data
     * @param customerService The service for customer data
     */
    @Inject
    public UserService(IUserRepository userRepository, ICustomerService customerService) {
        _userRepository = userRepository;
        _customerService = customerService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> registerUser(String username, String password, String password2, String email,
                                     String name, String phone, String city, String province) {
        List<String> errors = new ArrayList<>();

        // Validate username
        String usernameError = ValidationHelper.validateString(
                username, MIN_USERNAME_LENGTH, MAX_USERNAME_LENGTH, null, "Username"
        );
        if (usernameError != null) errors.add(usernameError);

        // Validate password
        String passwordError = ValidationHelper.validateString(
                password, MIN_PASSWORD_LENGTH, MAX_PASSWORD_LENGTH, null, "Password"
        );
        if (passwordError != null) errors.add(passwordError);
        if (!password.equals(password2)) errors.add("Passwords do not match");

        // Validate email
        String emailError = ValidationHelper.validateString(
                email, 0, 0, EMAIL_REGEX, "Email"
        );
        if (emailError != null) errors.add(emailError);

        // Validate customer details
        errors.addAll(_customerService.validateCustomer(name, phone, city, province));

        // Create customer and user if there are no errors
        if (errors.isEmpty()) {
            Customer customer = _customerService.createValidatedCustomer(name, phone, city, province);
            _userRepository.addUser(new User(username, password, email, customer));
        }

        return errors;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public User validateLogin(String username, String password) {
        User user = _userRepository.findUser(username);
        return user != null && user.getPassword().equals(password) ? user : null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ObjectProperty<User> getLoggedInUserProperty() {
        return _loggedInUser;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public User getLoggedInUser() {
        return _loggedInUser.get();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setLoggedInUser(User user) {
        _loggedInUser.set(user);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void logout() {
        _loggedInUser.set(null);
    }
}
