package io.github.Benmad551.dmvinfo;

public abstract class Vehicle {
    private final String vin;
    private final int manufactureYear;
    private final VehicleTypes vehicleType;

    public Vehicle(String vin, int manufactureYear, VehicleTypes vehicleTypes) {
        this.vin = vin;
        this.manufactureYear = manufactureYear;
        this.vehicleType = vehicleTypes;
    }
    public String getVin() {
        return vin;
    }
    public int getManufactureYear() {
        return manufactureYear;
    }
    public VehicleTypes getVehicleType() {
        return vehicleType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vehicle Information\n");
        sb.append("\t").append("VIN: ").append("\n");
        sb.append("\t").append("Manufacture Year: ").append(manufactureYear).append("\n");
        sb.append("\t").append("Vehicle Type: ").append(vehicleType).append("\n");
        return sb.toString();
    }
}
