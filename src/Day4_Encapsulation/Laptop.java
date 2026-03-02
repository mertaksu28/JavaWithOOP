package Day4_Encapsulation;

public class Laptop {
    private String brand;
    private String model;
    private int ram;
    private double price;

    public Laptop(String brand,String model){
        this.brand=brand;
        this.model=model;
        this.price=0;
        this.ram=0;
    }

    public Laptop(String brand,String model,int ram,double price){
        this(brand,model);
        this.ram=ram;
        this.price=price;
    }

    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public int getRam(){
        return ram;
    }

    public double getPrice(){
        return price;
    }

    public void setRam(int ram){
        if (ram>=0){
            this.ram=ram;
        }else {
            System.out.println("Invalid value");
        }
    }

    public void setPrice(double price){
        if (price>=0){
            this.price=price;
        }else {
            System.out.println("Price can not be negative");
        }
    }

    public void showInfo(){
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Ram : " + ram);
        System.out.println("Price : " + price);
    }
}
