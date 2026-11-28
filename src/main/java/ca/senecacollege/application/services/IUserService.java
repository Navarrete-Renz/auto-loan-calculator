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

import ca.senecacollege.application.models.User;
import javafx.beans.property.ObjectProperty;

import java.util.List;

public interface IUserService {

    /**
     * Validates a user's login credentials
     * @param username The username of the user
     * @param password The password of the user
     * @return The user object if the login credentials are valid, null otherwise
     */
    public User validateLogin(String username, String password);


    /**
     * Creates a new user and customer profile
     * This method validates both sets of data before linking the customer profile to the user.
     * The validated user is then added to the repository.
     * @param username The unique identifier for the user
     * @param password The password for the user
     * @param password2 The password confirmation
     * @param email The email address for the user
     * @param name The name of the user
     * @param phone The phone number of the user
     * @param city The city of the user
     * @param province The province of the user
     * @return A list of errors that occurred during registration,
     * or an empty list if no errors occurred
     */
    public List<String> registerUser(String username, String password, String password2, String email,
                                     String name, String phone, String city, String province);

    /**
     * Gets the logged-in user property
     * @return The logged-in user property
     */
    public ObjectProperty<User> getLoggedInUserProperty();

    /**
     * Retrieves the currently logged-in user
     * @return The currently logged-in user, or null if no user is logged in
     */
    public User getLoggedInUser();

    /**
     * Sets the currently logged-in user
     * @param user The user to set as logged-in
     */
    public void setLoggedInUser(User user);

    /**
     * Logs out the currently logged-in user
     */
    public void logout();
}
