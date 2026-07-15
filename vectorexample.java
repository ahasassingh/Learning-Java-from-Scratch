import java.util.Vector;

public class vectorexample {
    public static void main(String[] args){

        Vector<Integer> numbers = new Vector<>();

        numbers.add(100);
        numbers.add(200);
        numbers.add(300);
        System.out.println("Numbers in the vector: " + numbers);
        numbers.remove(1);
        System.out.println("Numbers in the vector after removing 200: " + numbers);

        System.out.println("Size of the vector: " + numbers.size());
        

    }
}
