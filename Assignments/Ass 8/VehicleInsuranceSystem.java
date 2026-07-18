class Vehicle {
    String registrationNumber;
    String model;
    int manufacturingYear;
 
    Vehicle(String registrationNumber, String model, int manufacturingYear) {
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
    }
 
    void displayVehicleInfo() {
        System.out.println("Registration No : " + registrationNumber);
        System.out.println("Model           : " + model);
        System.out.println("Manufactured In : " + manufacturingYear);
    }
}
 
class CarInsurance extends Vehicle {
    double premium;
 
    CarInsurance(String registrationNumber, String model, int manufacturingYear, double premium) {
        super(registrationNumber, model, manufacturingYear);
        this.premium = premium;
    }
 
    void displayPolicy() {
        System.out.println("\n----- Car Insurance Policy -----");
        super.displayVehicleInfo(); // accessing parent class method
        System.out.println("Premium         : Rs. " + premium);
    }
}
 
class BikeInsurance extends Vehicle {
    double premium;
 
    BikeInsurance(String registrationNumber, String model, int manufacturingYear, double premium) {
        super(registrationNumber, model, manufacturingYear);
        this.premium = premium;
    }
 
    void displayPolicy() {
        System.out.println("\n----- Bike Insurance Policy -----");
        super.displayVehicleInfo(); // accessing parent class method
        System.out.println("Premium         : Rs. " + premium);
    }
}
 
public class VehicleInsuranceSystem {
    public static void main(String[] args) {
        CarInsurance car = new CarInsurance("MH12AB1234", "Honda City", 2022, 8500.0);
        BikeInsurance bike = new BikeInsurance("MH12CD5678", "Royal Enfield", 2021, 2200.0);
 
        car.displayPolicy();
        bike.displayPolicy();
    }
}
