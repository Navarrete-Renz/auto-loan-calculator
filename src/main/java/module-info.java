module ca.senecacollege.application.apd_workshop03 {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.guice;

    // Open main application to JavaFX
    opens ca.senecacollege.application.apd_workshop03 to javafx.fxml;
    exports ca.senecacollege.application.apd_workshop03;

    // Open controllers to both JavaFX and Guice
    opens ca.senecacollege.application.controllers to javafx.fxml, com.google.guice;
    exports ca.senecacollege.application.controllers;

    // Open models so JavaFX properties can be read
    opens ca.senecacollege.application.models to javafx.base;

    // Export everything Guice needs to bind interfaces to implementations
    exports ca.senecacollege.application.models;
    exports ca.senecacollege.application.services;
    exports ca.senecacollege.application.calculations;

    // Export repositories
    exports ca.senecacollege.application.repository;
    exports ca.senecacollege.application.context;
}