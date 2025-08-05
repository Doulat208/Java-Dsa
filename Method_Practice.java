public class Method_Practice {
    public static void main(String_example[] args) {
        greet();
        System.out.println("Sum = "+ sum(5,10));
        int s = sum(20,20);
        System.out.println("s ="+s);
        
    }
    static void greet(){
        System.out.println("HelloGuys");
    }
    static int sum(int a, int b){
        int sum = a+b;
        return sum;
    }

}
