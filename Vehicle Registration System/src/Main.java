import service.RegistrationService;
import util.AppMenu;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RegistrationService service = new RegistrationService();
        AppMenu menu = new AppMenu(scanner, service);
        menu.dataVehicle();
        menu.run();
    }
}