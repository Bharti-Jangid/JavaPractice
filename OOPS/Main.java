package OOPS;

class Pen{
    String color;
    String type; 

    public void write(){
        System.out.print("Writing Something");
    }

    public void printColor(){
        System.out.println(this.color);
    }
}

class Student{
    String name;
    int  age;

    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    Student(String name , int age){
        this.name = name;
        this.age = age;
    }
}


public class Main {
    public static void main(String args[]){
        // Pen pen1 = new Pen();
        // pen1.color = "blue";
        // pen1.type = "gel";

        // Pen pen2 = new Pen();
        // pen2.color = "Black";
        // pen2.type = "BallPoint";

        // pen1.printColor();
        // pen2.printColor();

        Student s1 = new Student("Aman" , 24);
        // s1.name = "Bharti";
        // s1.age = 21;

        s1.printInfo();
    }
}
