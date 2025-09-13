package oops;

import static oops.Animal.color;

import static Recursion.CheckArraySort.check;

public class Student {

    // data member or instance variable
    int studentId;
    String studentName;
    double studentMarks;

    //Behaviour: member methods / functions
    public void showDetails(){
        System.out.println("Name : " + studentName);
        System.out.println("Id : " + studentId);
        System.out.println("Marks : " + studentMarks);
    }

    public void study(){
        System.out.println(studentName + " is studying.");
    }

    // Non parameterised Constructure
    public Student() {
        studentId = 0;
        studentName = "NULL";
        studentMarks = 0.0;
    }

    @Override
    protected void finalize() throws Throwable {
        // TODO Auto-generated method stub
        // super.finalize();
        System.out.println("Object is destroyed");
    }

    // Parameterised Constructure

    public Student(int studentId, String studentName, double studentMarks ){
        this.studentId = studentId;         // Use of this keywords
        this.studentName = studentName;
        this.studentMarks = studentMarks;
    }

    public static void main(String[] args) {
        Student A = new Student();
        A = new  Student();
        System.out.println(A);

        color();
    }

}
