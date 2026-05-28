package model;

public class Motorcycle extends Vehicle {

    private String engineType;

    public Motorcycle(String plateNumber, String ownerName, int registrationYear, String status, String engineType) {
        super(plateNumber, ownerName, "Motorcycle", registrationYear, status);
        this.engineType = engineType;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        if (engineType != null && (engineType.equalsIgnoreCase("Sport") || engineType.equalsIgnoreCase("Cruiser") || engineType.equalsIgnoreCase("Off-Road"))) {
            this.engineType = engineType;
        } else {
            System.out.println("Invalid Engine Type, must be [ Sport - Cruiser - Off-Road ].");
        }
    }

    @Override
    public String getRegistrationLabel() {
        return " Motorcycle - Engine : " + engineType;
    }

    @Override
    public String toString() {
        return super.toString() + " | Engine : " + engineType;
    }
}
