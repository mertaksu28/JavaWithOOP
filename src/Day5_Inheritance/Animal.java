package Day5_Inheritance;

///// Parent Class
public class Animal {
    private String name;
    private int age;

    public Animal(String name,int age){
        this.name=name;
        this.age=age;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public void takeBreath(){
        System.out.println(name + " is taking breath.");
    }

    public void sleep(){
        System.out.println(name + " is sleeping.");
    }



}
