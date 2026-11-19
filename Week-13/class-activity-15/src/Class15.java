import java.util.Scanner;

public class Class15 {
    public static void main(String[] args) throws Exception {
        ElectricCar myTesla = new ElectricCar();
        SportsCar mySportsCar = new SportsCar();
        Scanner scnr = new Scanner(System.in);

        myTesla.start();
        System.out.println("What year was the car made in?");
        myTesla.setYear(scnr.nextInt());


        myTesla.drive();
        System.out.println("What is the model?");
        myTesla.setModel(scnr.next());

        myTesla.charge();
        System.out.println("Is the car a hybrid? (1: Yes | 2: No)");
        if (scnr.nextInt() == 1) {
            myTesla.setHybrid(true);
        } else {
            myTesla.setHybrid(false);
        }

    //     System.out.println();

    //     mySportsCar.start();
    //     // mySportsCar.drive();
    //     mySportsCar.fastCar();
    }
}
