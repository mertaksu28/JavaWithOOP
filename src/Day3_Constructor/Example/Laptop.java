package Day3_Constructor.Example;

public class Laptop {
    String brand;
    String model;
    float ram;
    double price;

    public Laptop(String brand,String model){
        this.brand=brand;
        this.model=model;
        this.price=0;
        this.ram=0;
    }

    public Laptop(String brand,String model,float ram,double price){
        this(brand,model);
        this.ram=ram;
        this.price=price;
    }

    void showInfo(){
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Ram : " + ram);
        System.out.println("Price : " + price);
    }

}
