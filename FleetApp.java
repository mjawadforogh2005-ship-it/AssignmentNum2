import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {

    ArrayList<Vehicle> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\n1.Add Car");
            System.out.println("2.Add Bus");
            System.out.println("3.Show Vehicles");
            System.out.println("4.Service All");
            System.out.println("5.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) addCar();
            else if (choice == 2) addBus();
            else if (choice == 3) showAll();
            else if (choice == 4) serviceAll();
            else if (choice == 5) break;
        }
    }

    void addCar() {
        System.out.print("Model: ");
        String model = sc.nextLine();
        System.out.print("Year: ");
        int year = sc.nextInt();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Doors: ");
        int doors = sc.nextInt();
        sc.nextLine();

        list.add(new Car(model, year, price, doors));
    }

    void addBus() {
        System.out.print("Model: ");
        String model = sc.nextLine();
        System.out.print("Year: ");
        int year = sc.nextInt();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Capacity: ");
        int cap = sc.nextInt();
        sc.nextLine();

        list.add(new Bus(model, year, price, cap));
    }

    void showAll() {
        for (Vehicle v : list) {
            System.out.println(v);
        }
    }

    void serviceAll() {
        for (Vehicle v : list) {
            ((Servicable) v).performService();
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}
