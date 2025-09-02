package Task5;

public class Elevator {
    int currentFloor = 0;

    void goUp() {
        if (currentFloor < 10) {
            currentFloor++;
            System.out.println("Вы на " + currentFloor);
        } else {
            System.out.println("Это последний этаж, выше нельзя");
        }
    }

    void goDown() {
        if (currentFloor > 1) {
            currentFloor--;
            System.out.println("Вы на " + currentFloor);
        } else {
            System.out.println("Это первый этаж, ниже нельзя");
        }
    }

    void goToFloor(int floor) {
        if (floor <= 10 && floor >= 1) {
            currentFloor = floor;
            System.out.println("Вы на " + currentFloor);
        }
    }
}
