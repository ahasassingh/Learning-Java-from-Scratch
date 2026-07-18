abstract class shape{
    abstract void draw();

    void message(){
        System.out.println("This is a shape class");


    }
}

class circle extends shape{
    void draw(){
        System.out.println("drawing circle");

    }
}

public class abstractkeyword {
    public static void main(String[] args){
        shape s = new circle();
        s.draw();
        s.message();
    }
    
}
