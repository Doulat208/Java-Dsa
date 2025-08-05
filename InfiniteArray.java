public class InfiniteArray {
    public static void main(String_example[] args) {

        // For last values itmay show array index bound , but the question is based on infinite array so ... the logic is for innfinite array.

        int[] arr= {1, 3, 5, 7, 9, 44, 66, 77, 84, 88, 89, 90, 99, 108, 123, 135,154};  
        // int[] arr= {88, 84, 77 , 66, 44, 9, 7,6, 3,1};
        int target = 135;
        int ans = ans(arr, target);
        System.out.println(ans);


    }

    static int ans(int[] arr,int target){
        int start =0;
        int end = 1;
        while(target > arr[end]){
            int temp = end + 1;
            end = end + (end - start+1) * 2;
            start = temp;
        }
        return bsearch(arr, start, end, target);
    }

    static int bsearch(int[] arr,int start, int end, int target){
            // For Assending order array..
            while(start <= end){
                // int mid = (start + end ) / 2; // it might be a biger integer than int
                int mid = start + (end -start) /2 ;
                if (arr[mid] == target){
                    return mid;
                }
                else if(target < arr[mid]){
                    end = mid -1;
                }else{
                    start = mid +1;
                }
                
            }
            // System.out.println(arr[start]+","+arr[end]); 
        return -1;
    }
}
