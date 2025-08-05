package Recursion;
public class Recursion_SumOfDigits {
    public static void main(String[] args) {
        int s = sum(1230);
        System.out.println(s);
        int p = product(1230);
        System.out.println(p);
    }

    static int sum(int n){
        if(n == 0){
            return 0;
        }

        return (n%10) + sum(n/10);
    }

    static int product(int n){
        if(n%10 == n){
            return n;
        }

        return (n%10) * product(n/10);
    }
}
