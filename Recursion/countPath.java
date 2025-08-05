package Recursion;

public class countPath {
    public static void main(String[] args) {
        int maze = count(3,3);
        System.out.println((maze));
    }

    static int count(int r, int c){
        if(r == 1 || c == 1) return 1;

        return count(r, c-1) + count(r-1, c);
    }
}3
