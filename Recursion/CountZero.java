package Recursion;

public class CountZero {
    public static void main(String[] args) {
        int c = count(1111
        , 0);
        System.out.println(c);
    }

    static int count(int n, int c){
        if(n%10 == n){
            if(n==0) return ++c;
            else return c;
        }
        else if(n%10 == 0){
            return count(n/10, ++c);
        }
        else{
            return count(n/10, c);
        }
    }
}
