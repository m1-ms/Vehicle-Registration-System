package service;

import exception.DuplicatePlateException;
import exception.VehicleNotFoundException;
import model.Vehicle;

import java.util.*;
import java.util.stream.Collectors;

public class RegistrationService {

    private List<Vehicle> vehicleList = new ArrayList<>();
    private Map<String , Vehicle> plateIndex = new HashMap<>();
    private Set<String> registeredPlates = new HashSet<>();

    // Register
    public void registerVehicle(Vehicle vehicle){
        String plate = vehicle.getPlateNumber().toUpperCase();

        if (registeredPlates.contains(plate)){
            throw new DuplicatePlateException(plate);
        }

        vehicleList.add(vehicle);
        plateIndex.put(plate , vehicle);
        registeredPlates.add(plate);

        System.out.println(" Vehicle registered Successfully : " + plate);

    }


    // Find
    public Vehicle findByPlates(String plate){
        plate = plate.toUpperCase();

        if (!plateIndex.containsKey(plate)){
            throw new VehicleNotFoundException(plate);
        }
        return plateIndex.get(plate);
    }


    // Delete
    public void deleteVehicle(String plate){
        Vehicle vehicle = findByPlates(plate);
        plate = plate.toUpperCase();

        vehicleList.remove(vehicle);
        plateIndex.remove(plate);
        registeredPlates.remove(plate);

        System.out.println(" Vehicle Deleted : " + plate);
    }


    // Update Owner
    public void updateOwner(String plate , String newOwner){
        Vehicle vehicle = findByPlates(plate);
        vehicle.setOwnerName(newOwner);

        System.out.println(" Owner Update Successfully.");
    }


    // Get All
    public List<Vehicle> getAllVehicles(){
        return Collections.unmodifiableList(vehicleList);
    }


    // Filter By Type
    public List<Vehicle> filterByType(String type){
        return vehicleList.stream()
                .filter(vehicle -> vehicle.getVehicleType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }


    // Get Vehicles By Owner
    public List<Vehicle> getVehiclesByOwner(String ownerName){
        return vehicleList.stream()
                .filter(vehicle -> vehicle.getOwnerName().toLowerCase()
                        .contains(ownerName.toLowerCase()))
                .collect(Collectors.toList());
    }


    // Get  Expired Registrations
    public List<Vehicle> getExpiredRegistrations(int currentYear){
        return vehicleList.stream()
                .filter(vehicle -> (currentYear - vehicle.getRegistrationYear()) > 5)
                .sorted(Comparator.comparingInt(Vehicle:: getRegistrationYear))
                .collect(Collectors.toList());
    }


    // Get Sorted By Year
    public List<Vehicle> getSortedByYear(boolean ascending){
        Comparator<Vehicle> comparator = Comparator.comparing(Vehicle:: getRegistrationYear);
        if (!ascending) comparator = comparator.reversed();
        return vehicleList.stream().sorted(comparator).collect(Collectors.toList());
    }

    // Statistics Report
    public void printStatistics(){
        IntSummaryStatistics statistics = vehicleList.stream().mapToInt(Vehicle:: getRegistrationYear)
                .summaryStatistics();

        Map<String , Long> byType = vehicleList.stream()
                .collect(Collectors.groupingBy(Vehicle:: getVehicleType , Collectors.counting()));

        Map<Boolean , Long> byStatus = vehicleList.stream().collect(Collectors
                .partitioningBy(vehicle -> vehicle.getStatus().equalsIgnoreCase("ACTIVE"), Collectors.counting()));

        System.out.println(" ---- REGISTRATION STATISTICS ---- ");
        System.out.println(" - Total Vehicles  : " + statistics.getCount());
        System.out.println(" - Average Year    : " + (int) statistics.getAverage());
        System.out.println(" - Newest Vehicle  : " + statistics.getMax());
        System.out.println(" - Oldest Vehicle  : " + statistics.getMin());
        System.out.println(" ـــــــــــــــــــــــــــــــــــــــــــــــــــ ");
        System.out.println(" - Vehicles by Type:");
        byType.forEach((type, count) -> System.out.println("  " + type + " : " + count));
        System.out.println(" ـــــــــــــــــــــــــــــــــــــــــــــــــــ ");
        System.out.println(" - ACTIVE vehicles  : " + byStatus.get(true));
        System.out.println(" - EXPIRED vehicles : " + byStatus.get(false));
    }

}
