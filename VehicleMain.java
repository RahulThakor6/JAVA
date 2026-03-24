
class Vehicle {
    protected String vehicleNumber;
    protected String brand;
    protected String fuelType;

    
    Vehicle(String vehicleNumber, String brand, String fuelType) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.fuelType = fuelType;
    }

    
    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Fuel Type: " + fuelType);
    }
}


class Car extends Vehicle {
    protected int numberOfSeats;
    protected boolean ACavailable;

    
    Car(String vehicleNumber, String brand, String fuelType,
        int numberOfSeats, boolean ACavailable) {
        super(vehicleNumber, brand, fuelType);
        this.numberOfSeats = numberOfSeats;
        this.ACavailable = ACavailable;
    }

    
    
    void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Seats: " + numberOfSeats);
        System.out.println("AC Available: " + ACavailable);
    }
}


class ElectricCar extends Car {
    protected double batteryCapacity;
    protected double chargingTime;

    ElectricCar(String vehicleNumber, String brand, String fuelType,
                int numberOfSeats, boolean ACavailable,
                double batteryCapacity, double chargingTime) {
        super(vehicleNumber, brand, fuelType, numberOfSeats, ACavailable);
        this.batteryCapacity = batteryCapacity;
        this.chargingTime = chargingTime;
    }

    
    void displayDetails() {
        super.displayDetails();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Charging Time: " + chargingTime + " hrs");
    }
}


public class VehicleMain {
    public static void main(String[] args) {

        
        Vehicle v1 = new Vehicle("GJ01AB1234", "Tata", "Petrol");

        
        Car c1 = new Car("GJ02CD5678", "Hyundai", "Diesel", 5, true);

        
        ElectricCar e1 = new ElectricCar("GJ03EF9012", "Tata", "Electric",
                5, true, 75, 1.5);

        System.out.println("----- Vehicle Details -----");
        v1.displayDetails();

        System.out.println("\n----- Car Details -----");
        c1.displayDetails();

        System.out.println("\n----- Electric Car Details -----");
        e1.displayDetails();

        System.out.println("\n----- Upcasting Example -----");
        Vehicle v = new Car("GJ04GH3456", "Honda", "Petrol", 4, true);
        v.displayDetails(); // Calls Car version (runtime polymorphism)


        System.out.println("\n----- Downcasting Example -----");
        if (v instanceof Car) {
            Car c = (Car) v; // Downcasting
            System.out.println("Downcasting successful!");
            System.out.println("Seats: " + c.numberOfSeats);
        }

 
        if (e1 instanceof ElectricCar) {
            System.out.println("\nObject e1 is an ElectricCar");
	System.out.println("----------------------------------------");
	System.out.println("SHIVANK YADAV");
	System.out.println("ENrollment No:240390107057");

        }
    }
}