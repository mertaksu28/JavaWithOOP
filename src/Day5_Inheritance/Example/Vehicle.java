package Day5_Inheritance.Example;

public class Vehicle {
    private String brand;
    private String model;
    private int speed;

    public Vehicle(String brand, String model, int speed){
        this.brand=brand;
        this.model=model;
        this.speed=speed;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel(){
        return model;
    }

    public int getSpeed() {
        return speed;
    }

    public void drive(){
        System.out.println(brand + " " + model + " is driving!");
    }


}
