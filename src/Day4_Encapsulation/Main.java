package Day4_Encapsulation;

public class Main {
    static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("Mert",1000);
        bankAccount.showInfo();

        System.out.println("====================");

        bankAccount.deposit(500);
        bankAccount.withdraw(250);
        bankAccount.withdraw(5000);
        bankAccount.deposit(-500);

        System.out.println("================");

        bankAccount.showInfo();

        System.out.println("=============");

        Laptop laptop= new Laptop("Macbook", " Air M4");
        laptop.setPrice(2000);
        laptop.setRam(4);
        laptop.setPrice(-222);//Error
        laptop.setRam(-2);//Error

        laptop.showInfo();

    }
}
