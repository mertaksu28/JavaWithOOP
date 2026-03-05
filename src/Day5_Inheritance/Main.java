package Day5_Inheritance;

public class Main {
    static void main(String[] args) {
        Cat cat = new Cat("Kimba",2);
        cat.takeBreath(); ///Animal classindan geldi
        cat.sleep(); ///Animal classindan geldi
        cat.meow(); ///Cat classindan geldi

        System.out.println("------------------------");

        Dog dog = new Dog("Niko",3);
        dog.takeBreath(); /// Animal classindan geldi
        dog.sleep(); /// Animal classindan geldi
        dog.bark(); /// Dog classindan geldi

    }
}
