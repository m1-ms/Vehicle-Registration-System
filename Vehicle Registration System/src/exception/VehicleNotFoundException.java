package exception;

public class VehicleNotFoundException extends RuntimeException{

    public VehicleNotFoundException(String plateNumber){
        super(" No Vehicle found with Plate Number : " + plateNumber);
    }

}
