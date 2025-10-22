package garage;

public class Car {
    String brand;
    int model;
    float price;


    public Car(String brand,int model,float price){
        this.brand=brand;
        this.model=model;
        this.price=price;

    }
    public void detail(){

        System.out.println("Car  Brand: " + brand + ", Model: " + model + ", Price: $" + price);


    }

    public  void Compare(Car mycar){
        if (this.price>mycar.price){
            System.out.println(this.brand + " " + this.model + " is more expensive.");
        } else if (this.price<mycar.price) {
            System.out.println(mycar.brand + " " + mycar.model + " is more expensive.");
        }else {

            System.out.println("Both cars have the same price.");
        }


    }



}
