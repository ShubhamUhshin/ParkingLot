package domain;

import java.util.UUID;

public class Vehicle {

    private final UUID vehicleID;
    private final String vehicleNumber;
    private final VehicleType vehicleType;

    public enum VehicleType{
        BIKE, CAR, EV
    }

    public Vehicle(String vehicleNumber, VehicleType vehicleType){
        this.vehicleID = UUID.randomUUID();
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;

    }

    @Override
    public String toString() {
        return "Vehicle{" +
                " \n id=" + vehicleID +
                ", \n VehicleNumber='" + vehicleNumber +
                ", \n vehicleType=" + vehicleType +
                '}';
    }
}
