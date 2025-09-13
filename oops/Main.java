package oops;

abstract class Math {
    
    // Complete method 
    public void show(){
        System.out.println("Show method is called");
    }

    // Abstract method
    abstract public void cal();
}

class Add extends Math{
    public void cal(){
        System.out.println("Cal Method is Called");
        show();
    }
}

public class Main {
    public static void main(String[] args) {
        Math a = new Add();
        a.cal();
    }
}