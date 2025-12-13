package MathsInDSA;

public class FindIthBit {
    public static void main(String[] args) {
        int n = 5;
        int p = 3;
        int bit = findBit(n, p);
        int n2 = setBit(n, p);
        int n3 = resetBit(n, p);
        System.out.println(bit);
        System.out.println(n2);
        System.out.println(n3);
    }

    public static int findBit(int n, int p){
        // int x = (n & (int)Math.pow(2, p-1));
        int x = (n & (int)(1 << p-1));
        return x >> p-1;
    }
    
    public static int setBit(int n, int p){
        // int x = (n & (int)Math.pow(2, p-1));
        int x = (n | (int)(1 << p-1));
        return x;
    }

    public static int resetBit(int n, int p){
        // int x = (n & (int)Math.pow(2, p-1));
        int x = (n & (int)~(1 << p-1));
        return x;
    }
}
