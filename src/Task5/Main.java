package Task5;

public class Main {
    public static void main(String[] args) {
        Elevator elevator = new Elevator();
        elevator.goToFloor(5);
        elevator.goDown();
        elevator.goDown();
        elevator.goDown();
        elevator.goDown();
        elevator.goDown();
        elevator.goDown();
        elevator.goUp();
        elevator.goUp();
        elevator.goUp();
        elevator.goUp();
        elevator.goToFloor(9);
        elevator.goUp();
        elevator.goUp();
    }
}
