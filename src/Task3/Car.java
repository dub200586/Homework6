package Task3;

public class Car {
    String brand;
    int year;

    public Car(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void startEngine() {
        if (year > 2000) {
            System.out.println("Двигатель запущен у автомобиля " + brand);
        }else {
            System.out.println("Двигатель не запущен у автомобиля " + brand);
        }
    }

    void drive(int distance){
        System.out.println("Автомобиль проехал " + distance + " км");
    }
}
