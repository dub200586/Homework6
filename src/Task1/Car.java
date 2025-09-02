package Task1;

public class Car {
    String brand;
    int year;

    void startEngine() {
        if (year > 2000) {
            System.out.println("Двигатель запущен у автомобиля " + brand);
        }else {
            System.out.println("Двигатель не запущен у автомобиля " + brand);
        }
    }
}
