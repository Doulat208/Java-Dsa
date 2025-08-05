package Recursion;
public class Recursion_exp1 {
    public static void main(String[] args) {
        print(1);

    }

    static void print(int n){
        if(n==5){       // Base condition , to stop calling recursive function.
            
            System.out.println(n);
            return;
        }
        System.out.println(n);
        print(n+1);     // Reccursive calls, here it calls itself again and again.
    }
    
}
