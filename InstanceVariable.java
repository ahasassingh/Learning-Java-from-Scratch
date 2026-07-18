class student{
    String name;
    student(String name){
        this.name=name;

    }

    void display(){
        System.out.println("Name of the student is:"+name);
    }
}

public class InstanceVariable {
    public static void main(String[] args){
        student s= new student("Ahasas");
        s.display();
    }
    
}
