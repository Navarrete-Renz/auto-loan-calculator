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
package ca.senecacollege.application.repository;

import ca.senecacollege.application.models.Customer;
import ca.senecacollege.application.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepository implements IUserRepository{
    private List<User> users = new ArrayList<>();

    /**
     * {@inheritDoc}
     */
    @Override
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public User findUser(String username) {
        return users.stream().filter(user ->
                user.getUsername().equals(username)).findFirst().orElse(null);
    }

    // Hardcoded users
    UserRepository() {
        addUser(new User("User", "password", "user@email.com",
                new Customer("Renz Navarrete", "1234567890", "Toronto", "ON")));
        addUser(new User("Admin", "password", "admin@email.com",
                new Customer("Admin", "1234567890", "Toronto", "ON")));
    }
}
