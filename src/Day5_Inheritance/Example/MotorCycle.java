package Day5_Inheritance.Example;

public class MotorCycle extends Vehicle {

    public MotorCycle(String brand,String model,int speed){
        super(brand, model, speed);
    }

    public void wheelie(){
        System.out.println(getBrand() + " is going on wheelie:)");
    }

}
