import java.util.Arrays;
import java.util.Scanner;

public class Array_2D {
    public static void main(String_example[] args) {
        Scanner sc = new Scanner(System.in);
//        int[][] arr = new int[3][3];

//        int[][] arr = {
//                {1,2,3},
//                {4,5,6},
//                {7,8,9}
//        };
//        System.out.println(arr[2][1]);

        int[][] arr = new int[3][2];
//        System.out.println(arr.length);

        for (int r = 0; r < arr.length; r++) {
            for (int c = 0; c < arr[r].length; c++) {
                arr[r][c] = sc.nextInt();
            }
        }
//        for (int r = 0; r < arr.length; r++) {
//            for (int c = 0; c < arr[r].length; c++) {
//                System.out.print(arr[r][c] + " ");
//            }
//            System.out.println(" ");
//        }
        for (int[] ints : arr) {       // Enhanced for loop
            System.out.println(Arrays.toString(ints));
//            System.out.println(ints);     // error
        }

    }
}
