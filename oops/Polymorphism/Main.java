package oops.Polymorphism;

public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape();
        Circle circle = new Circle();
        Square square =new Square();

        // shape.area();
        // circle.area(); 

        Shape circle2 = new Circle();
        circle2.area();

    }
}
