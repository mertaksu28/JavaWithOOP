package Day4_Encapsulation;

public class BankAccount {
    /*
    Encapsulation(Kapsulleme)
    -içeriği gizle, sadece gerekli olanı dışarıya aç.
    Çözüm: private + getter/setter
    private = O değişkene sadece class içinden erişilebilir, dışarıdan kimse dokunamaz.
    getter = Değişkenin değerini oku
    setter = Değişkenin değerini değiştir (kontrollü şekilde)
     */

    private String accountOwner;
    private double balance;

    public BankAccount(String accountOwner,double balance){
        this.accountOwner=accountOwner;
        this.balance=balance;
    }

    //Getter - Bakiyeyi oku
    public double getBalance(){
        return balance;
    }

    //Getter - Hesap sahibini oku
    public String getAccountOwner(){
        return accountOwner;
    }

    // SETTER — para yatır (kontrollü)
    public void deposit(double amount){
        if (amount>0){
            balance = balance+ amount;
            System.out.println(amount + " $ money deposited. New balance: " + balance);
        }else {
            System.out.println("Invalid amoint!");
        }
    }

    //SETTER - para cek (kontrollu)
    public void withdraw(double amount){
        if (amount > 0 && amount<=balance){
            balance = balance - amount;
            System.out.println("Money withdrawn. New Balance: "+ balance);
        }else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
// Normalde yaptigim
//    public void setBalance(double balance) {
//        this.balance = balance;
//    }

    public void showInfo(){
        System.out.println("Account owner : " + accountOwner);
        System.out.println("Balance : " + balance);
    }

}
