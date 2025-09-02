package Task2;

public class Main {
    public static void main(String[] args) {
        Car citroenCar = new Car("Citroen", 2004);
        Car bmwCar = new Car("BMW", 2024);

        citroenCar.startEngine();
        bmwCar.startEngine();
    }
}
