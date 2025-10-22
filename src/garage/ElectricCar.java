package garage;

public class ElectricCar extends Car {
    int battery;

    public ElectricCar(String brand, int model, float price,int battery) {
        super(brand, model, price);
        this.battery=battery;
    }

   public void detail(){
        super.detail();

        System.out.println("Electric Car - Brand: " + brand + ", Model: " + model +
                ", Price: $" + price + ", Battery: " + battery + "kWh");


    }
}
