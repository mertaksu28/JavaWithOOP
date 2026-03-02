package Day2_Constructor;

public class Main {
    static void main(String[] args) {
        Car car1 = new Car("BMW","M4",200);
        car1.showInfo();

        System.out.println("---------------------------");

        Car car2 = new Car("Ford","Mustang",300);
        car2.showInfo();

        System.out.println("------------------------");

        Phone phone1 = new Phone("Iphone","17",1453);
        phone1.showInfo();

        System.out.println("===================");

        Phone phone2 = new Phone("Samsung","A71",750);
        phone2.showInfo();
    }
}
