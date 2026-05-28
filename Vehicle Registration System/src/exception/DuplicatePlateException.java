package exception;

public class DuplicatePlateException extends RuntimeException {

    public DuplicatePlateException(String plateNumber){
        super(" Plate Number already registered : " + plateNumber);
    }

}
