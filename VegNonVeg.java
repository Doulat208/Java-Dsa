import java.util.Arrays;

public class VegNonVeg {
    public static void main(String[] args) {
        int[] arr = {-11,-2,19,37,64,-18};
        int disSize = 3;
        int[] res = solution(arr, arr.length, disSize);
        System.out.println(Arrays.toString(res));
    }

    static int[] solution(int[] arr, int orderSize, int disSize){
        int i =0;
        int k = 0;
        int n = orderSize - disSize + 1;
        System.out.println(disSize);
        System.out.println(n);
        int[] res = new int[n];

        while(i < n){
            int c = 0;
            for(int j = i; j < i+n; j++){
                if(arr[j] < 0){
                    res[k] = arr[j];
                    k = k+1;
                    break;
                }else{
                    c = c+1;
                }
            }
            if(c == disSize){
                System.out.println(c);
                res[k] = 0;
                // k = k+1;
            }
            i = i+1;
        }

        return res;
    }

}
