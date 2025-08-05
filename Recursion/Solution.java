package Recursion;

public class Solution {
    public static void main(String[] args) {
        System.out.println(numberOfSteps(17));
    }
    static int numberOfSteps(int num) {
        return helper(num, 0);
    }

    static int helper(int n, int c){
        if(n == 0){
            return c;
        }
        else if(n%2 == 0){
            return helper(n/2, ++c);
        }
        else{
            return helper(n-1, ++c);
        }
    }
}
