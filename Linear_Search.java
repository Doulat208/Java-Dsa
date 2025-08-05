public class Linear_Search {
    public static void main(String_example[] args) {
        int[] num = {23,34,24,56,5,89,78,35,3,6,54};
//        int[] num = new int[6];
        int target = 78;
        int ans = linersearch(num, target);
        System.out.println("Index : "+ ans);
        ans = linersearch2(num, target);
        System.out.println("value : " + ans);
        ans = linersearchInRange(num, target,1,8);
        System.out.println("In range : " + ans);
        System.out.println("Min Value : "+ min(num));
        System.out.println("Max Value : "+ max(num));
    }

    // Lineaar search, returning index value
    static int linersearch(int[] arr, int target){

        //Check if the array is empty or not
        if(arr.length == 0)
            return  -1;

        for(int i=0; i< arr.length; i++) {
            int element = arr[i];
            if(element ==target)
                return i;
        }
        // if none of the return statement execute, means target not found
        return -1;
    }

    // Linear search , return the value
    static int linersearch2(int[] arr, int target){

        //Check if the array is empty or not
        if(arr.length == 0)
            return  -1;

        for (int element : arr) {
            if (element == target)
                return element;
        }
        // if none of the return statement execute, means target not found
        return -1;
    }
    // Lineaar search, returning index value in Range
    static int linersearchInRange(int[] arr, int target,int start, int end){

        //Check if the array is empty or not
        if(arr.length == 0)
            return  -1;

        for(int i=start; i< end; i++) {
            int element = arr[i];
            if(element ==target)
                return target;
        }
        // if none of the return statement execute, means target not found
        return -1;
    }

    // For search min value
    static int min(int[] arr){
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]< ans)
                ans = arr[i];
        }
        return  ans;
    }

    // For search max value
    static int max(int[] arr){
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] > ans)
                ans = arr[i];
        }
        return  ans;
    }
}
