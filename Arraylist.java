import java.util.ArrayList;

public class Arraylist{
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        System.out.println("Fruits in the list:"+ fruits);
        fruits.remove("Banana");
        System.out.println("Fruits in the list after removing Banana:"+ fruits);
    }
}
