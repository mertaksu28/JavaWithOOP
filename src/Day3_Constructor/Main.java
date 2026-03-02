package Day3_Constructor;

public class Main {
    static void main(String[] args) {
        Phone phone1 = new Phone("Apple","Iphone 17");
        phone1.showInfo();

        System.out.println("======================");

        Phone phone2 = new Phone("Samsung","A71",750);
        phone2.showInfo();

    }
}
