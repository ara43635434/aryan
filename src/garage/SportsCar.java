package garage;

public class SportsCar extends Car {
    int topspeed;

    public SportsCar(String brand, int model, float price, int topspeed) {
        super(brand, model, price);
        this.topspeed = topspeed;
    }

   public void detail() {
        super.detail();

        System.out.println("Sports Car - Brand: " + brand + ", Model: " + model +
                ", Price: $" + price + ", Top Speed: " + topspeed + " km/h");
    }
}
