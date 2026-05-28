package model;

public class Truck extends Vehicle {

    private double cargoCapacityTons;

    public Truck(String plateNumber, String ownerName, int registrationYear, String status, double cargoCapacityTons) {
        super(plateNumber, ownerName, "Truck", registrationYear, status);
        this.cargoCapacityTons = cargoCapacityTons;
    }

    public double getCargoCapacityTons() {
        return cargoCapacityTons;
    }

    public void setCargoCapacityTons(double cargoCapacityTons) {
        if (cargoCapacityTons >= 0.5 && cargoCapacityTons <= 100.0){
            this.cargoCapacityTons = cargoCapacityTons;
        } else {
            System.out.println(" Invalid Cargo Capacity, must be at least 0.5 Tons.");
        }
    }

    @Override
    public String getRegistrationLabel() {
        return " Commercial Truck - Cargo : " + cargoCapacityTons + " Tons";
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo : " + cargoCapacityTons + " Tons";
    }
}
