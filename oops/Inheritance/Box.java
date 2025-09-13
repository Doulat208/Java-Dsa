package oops.Inheritance;

public class Box {
    double l;
    double h;
    double w;

    Box(){
        this.l = -1;
        this.h = -1;
        this.w  = -1;
    }

    // cude
    Box(double side){
        this.w = side;
        this.h = side;
        this.l = side;
    }

    Box(double l, double h, double w){
        System.out.println("Its the parent class");
        this.l = l;
        this.w = w;
        this.h = h;
    }

    Box(Box old){
        this.l = old.l;
        this.h = old.h;
        this.w = old.w;
    }

    public void display(){
        System.out.println("Length : " + l);
        System.out.println("Hieght : " + h);
        System.out.println("Width : " + w);
    }
}
