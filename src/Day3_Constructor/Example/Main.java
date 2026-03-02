package Day3_Constructor.Example;

public class Main {
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop("Macbook Air","M4");
        laptop1.showInfo();

        System.out.println("=================");

        Laptop laptop2 = new Laptop("MSI","A7163",16,1500);
        laptop2.showInfo();
    }
}
