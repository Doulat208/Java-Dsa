package MathsInDSA;

public class FindUnique {
    public static void main(String[] args) {
        int[] arr = {1,2,2,1,5,3,3};
        int d = findNumber(arr);
        System.out.println(d);
    }

    public static int findNumber(int[] arr){
        int n = 0;
        for(int i=0; i < arr.length; i++){
            n ^= arr[i];
        }
        return n;
    }
}
