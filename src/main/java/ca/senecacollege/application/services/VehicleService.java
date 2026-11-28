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

import ca.senecacollege.application.models.Vehicle;
import ca.senecacollege.application.util.ValidationHelper;

import java.util.ArrayList;
import java.util.List;

import static ca.senecacollege.application.models.Vehicle.MAX_VEHICLE_COST;

public class VehicleService implements IVehicleService{
    /**
     * {@inheritDoc}}
     */
    @Override
    public List<String> validateVehicle(Vehicle vehicle) {
         List<String> errors = new ArrayList<>();

         // Collect type errors
        String typeError = ValidationHelper.validateNotEmpty(
                vehicle.getType(), "Vehicle type");
        if (typeError != null) errors.add(typeError);

        // Collect age errors
        String ageError = ValidationHelper.validateNotEmpty(vehicle.getAge()
                , "Vehicle age");
        if (ageError != null) errors.add(ageError);

        // Collect vehicle cost errors
        String vehicleError = ValidationHelper.validateNumber(
                vehicle.getPrice(), 0.0, MAX_VEHICLE_COST, true, "Vehicle price"
        );
        if (vehicleError != null) errors.add(vehicleError);

        return errors;
    }
}
