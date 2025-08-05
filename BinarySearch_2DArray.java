// import java.lang.reflect.Array;
import java.util.Arrays;

public class BinarySearch_2DArray {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},
                        {4,5,6},
                        {7,8,9}};
        System.out.println(Arrays.toString(search(arr, 7)));
    }

    static int[] search(int[][] matrix, int target){
        int r = 0;
        int c = matrix.length-1;
        while(r < matrix.length && c >= 0){
            if(matrix[r][c] == target)
                return new int[]{r,c};
            if(matrix[r][c] < target)
                r++;
            else if(matrix[r][c] > target)
                c--;
               
        }
        return new int[]{-1,-1};
        
    }
}
