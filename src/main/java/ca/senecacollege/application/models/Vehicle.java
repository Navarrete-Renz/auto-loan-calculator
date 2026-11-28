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

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;

public class Vehicle {
    public static final Integer MAX_VEHICLE_COST = 200000;

    private ObjectProperty<VehicleType> type;
    private ObjectProperty<VehicleAge> age;
    private DoubleProperty price;

    public Vehicle(VehicleType type, VehicleAge age, Double price) {
        this.type = new SimpleObjectProperty<>(type);
        this.age = new SimpleObjectProperty<>(age);
        this.price = new SimpleDoubleProperty(price);
    }

    public VehicleType getType() {
        return type.get();
    }

    public ObjectProperty<VehicleType> typeProperty() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type.set(type);
    }

    public VehicleAge getAge() {
        return age.get();
    }

    public ObjectProperty<VehicleAge> ageProperty() {
        return age;
    }

    public void setAge(VehicleAge age) {
        this.age.set(age);
    }

    public double getPrice() {
        return price.get();
    }

    public DoubleProperty priceProperty() {
        return price;
    }

    public void setPrice(double price) {
        this.price.set(price);
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "type=" + type.get() +
                ", age=" + age.get() +
                ", price=" + price.get() +
                '}';
    }
}
