package model;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String plateNumber, String ownerName, int registrationYear, String status, int numberOfDoors) {
        super(plateNumber, ownerName, "Car", registrationYear, status);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        if (numberOfDoors >= 1 && numberOfDoors <= 5){
            this.numberOfDoors = numberOfDoors;
        } else {
            System.out.println(" Invalid Number Of Doors , PLS Enter right Number. ");
        }
    }

    @Override
    public String getRegistrationLabel() {
        return " Passenger Car - Doors : " + numberOfDoors;
    }

    @Override
    public String toString() {
        return super.toString() + " | Doors : " + numberOfDoors;
    }
}
