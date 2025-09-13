package oops;

public class Dog extends Animal {
   public void dogColor(){
    super.color(); // Use of super keyword to refer the color() of parent
   }

   
   // Override the eating() method in child classs
   public void eating(){
    super.eating();
    System.out.println("Dog is eating");
   }
}
