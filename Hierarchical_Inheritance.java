class animal{
    void eat(){
        System.out.println("eating");
    }
}

class dog extends animal{
    void bark(){
        System.out.println("barking");
    }
}

class cat extends animal{
    void meow(){
        System.out.println("meowing");
    }
}

public class Hierarchical_Inheritance {
    public static void main(String[] args){
        animal a = new animal();
        dog d = new dog();
        cat c = new cat();

        a.eat();
        d.eat();
        d.bark();
        c.eat();
        c.meow();
    }
    
}
