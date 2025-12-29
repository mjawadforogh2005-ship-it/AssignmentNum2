public class Car extends Vehicle implements Servicable {

    private int doors;

    public Car(String model, int year, double price, int doors) {
        super(model, year, price);
        this.doors = doors;
    }

    @Override
    public double calculateInsuranceFee() {
        return basePrice * 0.05;
    }

    @Override
    public void performService() {
        System.out.println("Car service done");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15000;
    }

    @Override
    public String toString() {
        return "Car -> " + super.toString() + ", Doors: " + doors;
    }
}
