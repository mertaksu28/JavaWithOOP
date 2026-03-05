package Day5_Inheritance.Example;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("BMW","m4",420);
        car.openTrunk();

        MotorCycle motorCycle = new MotorCycle("Honda","x123",380);
        motorCycle.wheelie();

    }
}
