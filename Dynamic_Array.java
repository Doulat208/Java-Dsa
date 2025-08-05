import java.util.Arrays;

public class Dynamic_Array {

    public static void main(String[] args) {


    int[][] arr = {
                {1,2,3,4,5},
                {4,5},
                {7,8,9}
    };

    for (int row = 0; row < arr.length ; row++) {
            for (int c = 0; c < arr[row].length; c++) {
                System.out.print(arr[row][c] + " ");
            }
            System.out.println(" ");
        }
    for (int[] ints : arr) {       // Enhanced for loop
            System.out.println(Arrays.toString(ints));
//            System.out.println(ints);     // error
        }

    }
}
