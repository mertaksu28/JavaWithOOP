package Day3_Constructor;

public class Phone {
    /*
    Constructor
    This keywordu 3 farkli yerde kullanilir
    1- Field ile parametreyi ayirt etmek icin
    2- Bir constructordan baska bir cunstractoru cagirmak icin
    3- Metotdan mevcut nesneyi dondurmek icin
     */

    /*
    Senaryo:
    Bazen nesne oluştururken bazı bilgileri vermek istemeyebilirsin.
    Mesela fiyatı bilmiyorsun ama yine de telefon nesnesi oluşturmak istiyorsun.
     */

    String brand;
    String model;
    double price;

    // 1. Constructor — sadece marka ve model
    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.price = 0.0; // fiyat bilinmiyor
    }

    // 2. Constructor — marka, model ve fiyat
    public Phone(String brand, String model, double price) {
        this(brand, model); // 1. constructor'ı çağırıyor
        this.price = price;
    }

    /*
    this(brand, model) satırı ne yapıyor?

    2. constructor içinden 1. constructor'ı çağırıyor
    Kod tekrarını önlüyor
    *** Bu satır constructor'ın her zaman ilk satırı olmak zorunda!
     */

    void showInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

}
