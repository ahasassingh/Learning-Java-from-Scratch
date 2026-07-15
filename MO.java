class vehicle {

    void maxspeed(){
        System.out.println("maximum speed is 100km/h");
    }
}

class car extends vehicle {
    void maxspeed(){
        System.out.println("Maximum speed is 200km/h");
    }
}

class bike extends vehicle {
    void maxspeed(){
        System.out.println("Maximum speed is 300km/h");
    }
}

public class MO {
    public static void main(String[] args){
        vehicle v = new vehicle();
        vehicle c = new car();
        vehicle b = new bike();

        v.maxspeed();
        c.maxspeed();
        b.maxspeed();
    }
}