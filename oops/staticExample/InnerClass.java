package oops.staticExample;

public class InnerClass {

    // Here we can only do static to the Inner  class, not outer aand it did not depend on the object on the outer class "InnerClass"
    static class Test{
        String name;

        Test(String name){
            this.name = name;
        }

        @Override
        public String toString() {
            // TODO Auto-generated method stub
            return "hello";
        }
    }

    public static void main(String[] args) {

        // Without static class Test we cant use it inside the main function
        Test a = new Test("Doulat");
        Test b = new Test("Harsh");

        System.out.println(a);

        System.out.println(a.name);
        System.out.println(b.name);
    }
}
