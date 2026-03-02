package Day2_Constructor;

public class Phone {
    String brand;
    String model;
    double price;

    public Phone(String brand,String model,double price){
        this.brand=brand;
        this.model=model;
        this.price=price;
    }

    void showInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

}
