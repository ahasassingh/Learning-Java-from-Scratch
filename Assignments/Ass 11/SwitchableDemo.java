interface Switchable {
    void turnOn();
}
 
class Light implements Switchable {
    String location;
 
    Light(String location) {
        this.location = location;
    }
 
    public void turnOn() {
        System.out.println("Light in the " + location + " is now ON.");
    }
}
 
class Fan implements Switchable {
    String location;
    int speed;
 
    Fan(String location, int speed) {
        this.location = location;
        this.speed = speed;
    }
 
    public void turnOn() {
        System.out.println("Fan in the " + location + " is now ON at speed " + speed + ".");
    }
}
 
public class SwitchableDemo {
    public static void main(String[] args) {
        Switchable livingRoomLight = new Light("Living Room");
        Switchable bedroomFan = new Fan("Bedroom", 3);
 
        livingRoomLight.turnOn();
        bedroomFan.turnOn();
    }
}
