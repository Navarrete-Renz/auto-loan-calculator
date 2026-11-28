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
package ca.senecacollege.application.context;

import ca.senecacollege.application.repository.*;
import ca.senecacollege.application.services.*;
import ca.senecacollege.application.calculations.*;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import javafx.stage.Stage;

public class AppInitializer extends AbstractModule {
    private final Stage primaryStage;

    public AppInitializer(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    protected void configure() {
        bind(IUserRepository.class).to(UserRepository.class).in(Singleton.class);
        bind(IUserService.class).to(UserService.class).in(Singleton.class);
        bind(ICustomerService.class).to(CustomerService.class).in(Singleton.class);
        bind(ILoanRepository.class).to(LoanRepository.class).in(Singleton.class);
        bind(ILoanService.class).to(LoanService.class).in(Singleton.class);
        bind(IAmortizationService.class).to(AmortizationService.class).in(Singleton.class);
        bind(IVehicleService.class).to(VehicleService.class).in(Singleton.class);
        bind(LoanCalculation.class).to(FixedRateLoan.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    public Stage getPrimaryStage() {
        return primaryStage;
    }

}
