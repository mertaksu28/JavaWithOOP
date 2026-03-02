package Day1_ClassAndObject;

public class Main {
    static void main(String[] args) {
        Car car1 = new Car();
        car1.brand="BMW";
        car1.model="M4";
        car1.speed=120;

        Car car2 = new Car();
        car2.brand="Ford";
        car2.model="Mustang";
        car2.speed=250;

        System.out.println("Info from Car first");
        car1.showInfo();
        System.out.println("Info from Car second");
        car2.showInfo();

    }

}
