package Day2_Constructor;

public class Car {
    String brand;
    String model;
    int speed;

    //Constructor
    public Car(String brand,String model,int speed){
        this.brand=brand;//this.brand:Class in kendi degiskeni ama parametredeki brand constuctordaki parametreye girilen deger(İkisinin ismi aynı olduğu için this ile ayırt ediyoruz.)
        this.model=model;
        this.speed=speed;
    }

    void showInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Speed: " + speed);
    }

}
