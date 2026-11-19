public class Vehicle {
    private int year = 0;

    public void setYear(int newYear) {
        year = newYear;
        System.out.println("Car was made in " + year);
    }

    public int getYear() {
        return year;
    }

    void start() {
        System.out.println("Vehicle is starting.");
    }
}

class Car extends Vehicle {
    private String model = "Undefined";

    public void setModel(String newModel) {
        model = newModel;
        System.out.println("Model: " + model);
    }

    public String getModel() {
        return model;
    }


    void drive() {
        System.out.println("Car is driving.");
    }
}

class ElectricCar extends Car {
    private boolean hybrid = false;

    public void setHybrid(Boolean newHybrid) {
        if (newHybrid == true) {
            hybrid = true;
            System.out.println("Car is a hybrid.");
        } else {
            System.out.println("Car is not a hybrid.");
        }
    }

    public Boolean getHybrid() {
        return hybrid;
    }

    void charge() {
        System.out.println("Charging the battery...");
    }
}

class SportsCar extends Car {
    private Boolean turbo = false;

    public void setTurbo(Boolean newTurbo) {
        if (newTurbo == true) {
            turbo = true;
            System.out.println("Car has a turbo.");
        } else {
            System.out.println("Car does not have a turbo.");
        }
    }

    public Boolean getHybrid() {
        return turbo;
    }
    void fastCar() {
        System.out.println("Vehicle is fast.");
    }
}