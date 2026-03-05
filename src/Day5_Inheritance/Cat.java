package Day5_Inheritance;

/// Child Class
/// Extends Animal demek; Ben animal classindan miras aliyorum, animal class inin her seyi bende de var demek.
public class Cat extends Animal {

    public Cat(String name, int age){
        super(name, age); /// Animal in constructor unu cagir, isim ve yasi ona ver demek.
    }

    /// Sadece kediye ozgu metot animalda yok.
    public void meow(){
                        ///getName() : Name field i animal da private, direkt name yazamiyiz bu yuzden Getter kullaniyoruz.
        System.out.println(getName() + " is meowing!");
    }

}
