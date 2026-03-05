package Day5_Inheritance.Example;

public class Car extends Vehicle{

    public Car(String brand,String model,int speed){
        super(brand, model, speed);
    }

    public void openTrunk(){
        System.out.println(getBrand() + " opened trunk!");
    }

}
