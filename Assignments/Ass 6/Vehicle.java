public class Vehicle {
    private String name;
    private String type;
    private int speed;
 
    Vehicle(String name, String type, int speed) {
        this.name = name;
        this.type = type;
        this.speed = speed;
    }
 
    // Inner class - has access to the outer class's private members
    class VehicleDetails {
        void display() {
            System.out.println("Vehicle Name : " + name);
            System.out.println("Vehicle Type : " + type);
            System.out.println("Top Speed    : " + speed + " km/h");
        }
    }
 
    // Interface used to demonstrate the anonymous class
    interface Action {
        void performAction();
    }
 
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Tesla Model 3", "Electric Car", 250);
 
        // Using the inner class to display vehicle details
        Vehicle.VehicleDetails details = vehicle.new VehicleDetails();
        details.display();
 
        // Anonymous class implementing the Action interface
        Action startAction = new Action() {
            public void performAction() {
                System.out.println("\nAction: " + vehicle.name + " is starting the engine...");
            }
        };
        startAction.performAction();
    }
}
