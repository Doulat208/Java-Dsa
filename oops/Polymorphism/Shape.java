package oops.Polymorphism;

public class Shape {

    void area() {
        System.out.println("I am in Shape");
    }

    // It can't be override because, no matter what only the parent class method is called whenever you called it
    // Its does not deal with any object, its only belong to class 
    static void weight(){
        System.err.println("Its a static method");
    }

    // Final is used to prevent overriding
    // final void area() {
    //     System.out.println("I am in Shape");
    // }
}
