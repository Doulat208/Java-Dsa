package oops.Inheritance;

public class BoxWeight extends Box{
    double weight;

    BoxWeight(){
        this.weight = -1;
    }

    BoxWeight( BoxWeight other){
        super(other);
        weight = other.weight;
    }

    BoxWeight(double l, double h, double w, double weight){
        // super.l = l;
        // super.h = h;
        // super.w = w;
        // super() must be called first to call the parent class constructor
        super(l,h,w);
        System.out.println("its the child class");
        this.weight = weight;
    }

    public void display(){
        super.display();
        System.out.println("Weight : " + weight);
    }
}
