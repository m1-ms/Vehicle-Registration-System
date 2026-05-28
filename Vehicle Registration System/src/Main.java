import exception.*;
import model.*;
import service.RegistrationService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        RegistrationService service = new RegistrationService();

        // Now Data
        service.registerVehicle(new Car("CAR-001", "Ahmed Ali", 2020, "ACTIVE",4));
        service.registerVehicle(new Car("CAR-002", "Sara Kamel", 2024, "ACTIVE" , 2));
        service.registerVehicle(new Truck("TRK-001", "Mohamed Said",2017, "ACTIVE", 50.5));
        service.registerVehicle(new Truck("TRK-002", "Laila Nour", 2018, "ACTIVE" , 20.5));
        service.registerVehicle(new Motorcycle("MOT-001", "Omar Fathi", 2023, "ACTIVE" , "Sport"));
        service.registerVehicle(new Motorcycle("MOT-002", "Nadia Hamed", 2025, "ACTIVE","Cruiser"));

        while (true) {
            printMenu();

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    // Register

                    case 1:
                        System.out.print(" Plate Number : ");
                        String plate = scanner.nextLine();

                        System.out.print(" Owner Name : ");
                        String owner = scanner.nextLine();

                        System.out.print(" Type [ Car / Truck / Motorcycle ] : ");
                        String type = scanner.nextLine();

                        System.out.print(" Year : ");
                        int year = scanner.nextInt();
                        scanner.nextLine();

                        try {
                            if (type.equalsIgnoreCase("Car")) {
                                System.out.print(" Number of Doors : ");
                                int doors = scanner.nextInt();
                                scanner.nextLine();
                                service.registerVehicle(new Car(plate, owner, year, "ACTIVE", doors));

                            } else if (type.equalsIgnoreCase("Truck")) {
                                System.out.print(" Cargo Capacity [Tons] : ");
                                double cargo = scanner.nextDouble();
                                scanner.nextLine();
                                service.registerVehicle(new Truck(plate, owner, year, "ACTIVE", cargo));

                            } else if (type.equalsIgnoreCase("Motorcycle")) {
                                System.out.print(" Engine Type [ Sport / Cruiser / Off-Road ] : ");
                                String engine = scanner.nextLine();
                                service.registerVehicle(new Motorcycle(plate, owner, year, "ACTIVE", engine));

                            } else {
                                System.out.println(" Invalid type!");
                            }
                        } catch (DuplicatePlateException e) {
                            System.out.println(" Error : " + e.getMessage());
                        }
                        break;

                    // Search

                    case 2:
                        System.out.print(" Enter Plate Number : ");
                        String searchPlate = scanner.nextLine();
                        try {
                            System.out.println(service.findByPlates(searchPlate));
                        } catch (VehicleNotFoundException e) {
                            System.out.println(" Error : " + e.getMessage());
                        }
                        break;

                    // Update Owner

                    case 3:
                        System.out.print(" Enter Plate Number : ");
                        String updatePlate = scanner.nextLine();
                        System.out.print(" New Owner Name : ");
                        String newOwner = scanner.nextLine();
                        try {
                            service.updateOwner(updatePlate, newOwner);
                        } catch (VehicleNotFoundException e) {
                            System.out.println(" Error : " + e.getMessage());
                        }
                        break;

                    // Delete

                    case 4:
                        System.out.print(" Enter Plate Number : ");
                        String deletePlate = scanner.nextLine();
                        try {
                            service.deleteVehicle(deletePlate);
                        } catch (VehicleNotFoundException e) {
                            System.out.println(" Error : " + e.getMessage());
                        }
                        break;

                    // List All

                    case 5:
                        System.out.println(" --- All Vehicles --- ");
                        for (Vehicle v : service.getAllVehicles()) {
                            System.out.println(v);
                        }
                        break;

                    // Exit

                    case 0:
                        System.out.println(" Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println(" Invalid choice, please enter a number from the menu.");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println(" Invalid input. PLS Enter a Number.");
                scanner.nextLine();
            }
        }
    }

    static void printMenu() {
        System.out.println(" ـــــــــــــــــــــــــــــــــــــــــــــــــــ ");
        System.out.println("     VEHICLE SYSTEM  ");   // Version 1.01
        System.out.println(" ـــــــــــــــــــــــــــــــــــــــــــــــــــ ");
        // Version 1.01
        System.out.println("1. Register New Vehicle");
        System.out.println("2. Search Vehicle by Plate");
        System.out.println("3. Update Owner Name");
        System.out.println("4. Delete Vehicle");
        System.out.println("5. List All Vehicles");

        // Version 1.02
//        System.out.println("6. Filter by Vehicle Type");
//        System.out.println("7. Show Owner History");
//        System.out.println("8. Show Expired Registrations");
//        System.out.println("9. Statistics Report");

        System.out.println("0. Exit");
        System.out.println(" ـــــــــــــــــــــــــــــــــــــــــــــــــــ ");
        System.out.print("Enter your choice: ");
    }
}