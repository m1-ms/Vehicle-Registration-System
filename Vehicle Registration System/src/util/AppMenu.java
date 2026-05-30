package util;

import exception.*;
import model.*;
import service.RegistrationService;
import util.InputValidator;
import java.util.Scanner;

public class AppMenu {

    private Scanner scanner;
    private RegistrationService service;

    public AppMenu(Scanner scanner, RegistrationService service) {
        this.scanner = scanner;
        this.service = service;
    }

    public void dataVehicle() {
        // Now Data
        service.registerVehicle(new Car("CAR-001", "Ahmed Ali", 2019, "EXPIRED", 4));
        service.registerVehicle(new Car("CAR-002", "Sara Kamel", 2023, "ACTIVE", 2));
        service.registerVehicle(new Truck("TRK-001", "Mohamed Said", 2021, "ACTIVE", 10.0));
        service.registerVehicle(new Truck("TRK-002", "Laila Nour", 2017, "EXPIRED", 5.5));
        service.registerVehicle(new Motorcycle("MOT-001", "Omar Fathi", 2022, "ACTIVE", "Sport"));
        service.registerVehicle(new Motorcycle("MOT-002", "Nadia Hamed", 2024, "ACTIVE", "Cruiser"));

        // Extra Data
        service.registerVehicle(new Car("CAR-003", "Ayman Mohamed", 2010, "EXPIRED", 6));
        service.registerVehicle(new Truck("TRK-003", "Mohamed Ayman", 2010, "EXPIRED", 80.0));
        service.registerVehicle(new Motorcycle("MOT-003", "Ahmed Ali", 2010, "EXPIRED", "Off-Road"));
    }

    private void printMenu() {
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
        System.out.println("6. Filter by Vehicle Type");
        System.out.println("7. Show Owner History");
        System.out.println("8. Show Expired Registrations");
        System.out.println("9. Statistics Report");

        System.out.println("0. Exit");
        System.out.println(" ـــــــــــــــــــــــــــــــــــــــــــــــــــ ");
        System.out.print("Enter your choice: ");
    }

    public void run(){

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
                            InputValidator.validatePlateNumber(plate.toUpperCase());
                            InputValidator.validateOwnerName(owner);
                            InputValidator.validateVehicleType(type);
                            InputValidator.validateYear(year);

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

                    // Filter by Type

                    case 6:
                        System.out.print(" Enter Type [ Car / Truck / Motorcycle ] : ");
                        String filterType = scanner.nextLine();
                        service.filterByType(filterType).forEach(System.out::println);
                        break;

                    // Owner History

                    case 7:
                        System.out.print(" Enter Owner Name : ");
                        String ownerSearch = scanner.nextLine();
                        service.getVehiclesByOwner(ownerSearch).forEach(System.out:: println);
                        break;

                    // Expired Registrations

                    case 8:
                        System.out.println(" --- Expired Registrations --- ");
                        service.getExpiredRegistrations(2026).forEach(System.out::println);
                        break;

                    // Statistics Report

                    case 9:
                        service.printStatistics();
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
                System.out.println(" Invalid input , PLS Enter a Number.");
                scanner.nextLine();
            }
        }
    }

}
