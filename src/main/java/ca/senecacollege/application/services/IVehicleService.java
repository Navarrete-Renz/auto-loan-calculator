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

import java.util.List;

public interface IVehicleService {
    /**
     * Validates a vehicle
     * This method validates all the fields of the vehicle.
     * @param vehicle The vehicle to validate
     * @return A list of errors that occurred during validation,
     *         null if the vehicle is valid
     */
    public List<String> validateVehicle(Vehicle vehicle);
}
