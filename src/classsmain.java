import garage.Car;
import garage.ElectricCar;
import garage.SportsCar;

import java.util.Scanner;

public class classsmain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter detail of the Car: ");
        System.out.println("brand: ");
        String brand = sc.nextLine();

        System.out.println("model: ");
        int model = sc.nextInt();

        System.out.println("price:");
        float price=sc.nextFloat();

        Car c1 = new Car(brand,model,price);

        System.out.println("Enter detail of the ElectricCar: ");
        System.out.println("brand: ");
        String brand2 = sc.next();

        System.out.println("model: ");
        int model2 = sc.nextInt();

        System.out.println("price:");
        float price2=sc.nextFloat();
        System.out.println("Battery: ");
        int battery = sc.nextInt();
        ElectricCar E1 = new ElectricCar(brand2,model2,price2,battery);



        System.out.println("Enter detail of the SportCar: ");

        System.out.println("brand: ");
        String brand3 = sc.next();

        System.out.println("model: ");
        int model3 = sc.nextInt();

        System.out.println("price:");
        float price3=sc.nextFloat();
        System.out.println("speed: ");
        int speed = sc.nextInt();
        SportsCar SP = new SportsCar(brand3,model3,price3,speed);


        System.out.println("-------display--------");
        c1.detail();
        System.out.println();
        E1.detail();
        System.out.println();
        SP.detail();
        System.out.println("-------Comparision-------");
        c1.Compare(E1);
        E1.Compare(SP);
        SP.Compare(c1);



    }


}
