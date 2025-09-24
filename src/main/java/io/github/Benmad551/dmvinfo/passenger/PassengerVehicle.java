package io.github.Benmad551.dmvinfo.passenger;

import io.github.Benmad551.dmvinfo.Vehicle;
import io.github.Benmad551.dmvinfo.VehicleTypes;

public abstract class PassengerVehicle extends Vehicle {
    private final Makes make;


    public PassengerVehicle(
            String vin,
            int manufactureYear,
            Makes make
    ) {
        super(
            vin,
            manufactureYear,
            VehicleTypes.PASSENGER
        );
    this.make = make;
    }
}
