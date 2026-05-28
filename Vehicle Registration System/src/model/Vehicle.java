package model;

import java.util.Objects;

public abstract class Vehicle {

    String plateNumber;
    String ownerName;
    String vehicleType;
    int registrationYear;
    String status;

    public Vehicle(String plateNumber, String ownerName, String vehicleType, int registrationYear, String status) {
        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationYear = registrationYear;
        this.status = status;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getRegistrationYear() {
        return registrationYear;
    }

    public String getStatus() {
        return status;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName!=null && ownerName.length()>=3 && ownerName.matches("[A-Za-z ]+")){
            this.ownerName = ownerName;
        }
        else {
            System.out.println(" Invalid OwnerName , PLS Try Again.");
        }
    }

    public void setStatus(String status) {
        // I use here [.equalsIgnoreCase - .toUpperCase] to user can write [ACTIVE / active] [EXPIRED / expired]
        if (status!=null && (status.equalsIgnoreCase("ACTIVE") || status.equalsIgnoreCase("EXPIRED"))) {
            this.status = status.toUpperCase();
        } else {
            System.out.println(" Invalid Status, must be ACTIVE or EXPIRED.");
        }
    }

//    public void setVehicleType(String vehicleType) {
//        if (vehicleType!=null && (vehicleType.equalsIgnoreCase("Car") || vehicleType.equalsIgnoreCase("Truck") || vehicleType.equalsIgnoreCase("Motorcycle"))){
//            this.vehicleType = vehicleType.toUpperCase();
//        } else {
//            System.out.println(" Invalid Vehicle Type , must be [ Car - Truck - Motorcycle ].");
//        }
//    }

    @Override
    public String toString() {
        return " [ " + plateNumber + " ] " + " | " + vehicleType + " | " + " Owner : " + ownerName + " | " + " Years : " + registrationYear + " | " + " Status : " + status;
    }

    public abstract String getRegistrationLabel();

    @Override
    public boolean equals(Object obj) {
//        return super.equals(obj);
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Vehicle vehicle = (Vehicle) obj;
        return plateNumber.equalsIgnoreCase(vehicle.plateNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(plateNumber.toLowerCase());
    }
}
