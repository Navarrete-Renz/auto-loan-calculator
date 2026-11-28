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

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class User {
    public static final Integer MIN_USERNAME_LENGTH = 3;
    public static final Integer MAX_USERNAME_LENGTH = 20;
    public static final Integer MIN_PASSWORD_LENGTH = 8;
    public static final Integer MAX_PASSWORD_LENGTH = 20;
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9_]+@[a-zA-Z.]+\\.(com|ca)$";

    private StringProperty username;
    private StringProperty password;
    private StringProperty email;
    private ObjectProperty<Customer> customerProfile;

    public User(String username, String password, String email, Customer customerProfile) {
        this.username = new SimpleStringProperty(username);
        this.password = new SimpleStringProperty(password);
        this.email = new SimpleStringProperty(email);
        this.customerProfile = new SimpleObjectProperty<>(customerProfile);
    }

    public String getUsername() {
        return username.get();
    }

    public StringProperty usernameProperty() {
        return username;
    }

    public void setUsername(String username) {
        this.username.set(username);
    }

    public String getPassword() {
        return password.get();
    }

    public StringProperty passwordProperty() {
        return password;
    }

    public void setPassword(String password) {
        this.password.set(password);
    }

    public String getEmail() {
        return email.get();
    }

    public StringProperty emailProperty() {
        return email;
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public Customer getCustomerProfile() {
        return customerProfile.get();
    }

    public ObjectProperty<Customer> customerProfileProperty() {
        return customerProfile;
    }

    public void setCustomerProfile(Customer customerProfile) {
        this.customerProfile.set(customerProfile);
    }

    @Override
    public String toString() {
        return "User{" +
                "username=" + username +
                ", password=" + password +
                ", email=" + email +
                ", customerProfile=" + customerProfile +
                '}';
    }
}
