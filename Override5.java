package DAY5;


class Vehicle {
    void startEngine() {
        System.out.println("Vehicle Started");
    }

    double calculateMileage() {
        return 0;
    }

    void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }
}

class PetrolCar extends Vehicle {
    void startEngine() {
        System.out.println("Petrol Engine Started");
    }

    double calculateMileage() {
        return 20;
    }

    void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {
    void startEngine() {
        System.out.println("Electric Motor Started");
    }

    double calculateMileage() {
        return 100;
    }

    void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {
    void startEngine() {
        System.out.println("Hybrid Engine Started");
    }

    double calculateMileage() {
        return 25;
    }

    void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class Override5 {
    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.startEngine();
        System.out.println(v.calculateMileage());
        v.displayVehicleDetails();

        v = new ElectricCar();
        v.startEngine();
        System.out.println(v.calculateMileage());
        v.displayVehicleDetails();

        v = new HybridCar();
        v.startEngine();
        System.out.println(v.calculateMileage());
        v.displayVehicleDetails();
    }
}
