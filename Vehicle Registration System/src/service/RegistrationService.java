package service;

import exception.DuplicatePlateException;
import exception.VehicleNotFoundException;
import model.Vehicle;

import java.util.*;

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

}
