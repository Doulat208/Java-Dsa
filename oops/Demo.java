package oops;

public class Demo {
    public static void main(String[] args) {
        
        // Create object of student 
        // Student s1; 

        Student s1 = new Student();
        Student s2 = new Student();
        

        
        s1.studentId = 10;
        s1.studentName ="Ram";
        s1.studentMarks = 30.5;
        
        s1.showDetails();
        s1.study();
        
        s2.studentId = 20;
        s2.studentName ="Shyam";
        s2.studentMarks = 50.5;
        
        s2.showDetails();
        s2.study();
        
        // create object with non parameterised const
        Student s3 = new Student();
        s3.showDetails();

        // create object with parameterised const
        Student s4 = new Student(10, "Ram", 45.6);
        s4.showDetails();
        
        // Inheritance by Dog and Animal
        Dog d1 = new Dog();
        d1.eating();
        d1.dogColor();

    }
}
