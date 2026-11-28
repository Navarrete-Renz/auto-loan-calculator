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

import ca.senecacollege.application.models.User;

public interface IUserRepository {
    /**
     * Adds a user to the repository.
     * @param user The user to add.
     */
    void addUser(User user);

    /**
     * Finds a user by username.
     * @param username The username of the user to find.
     * @return The user with the specified username, or null if not found.
     */
    User findUser(String username);
}
