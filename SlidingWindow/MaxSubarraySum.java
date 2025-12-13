package SlidingWindow;

public class MaxSubarraySum {

    // Here i used prefix array, which include sum of every elements till that index
    static int maxSum(int[] arr, int k){
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for(int i=1; i < arr.length; i++){
            prefix[i] = arr[i] + prefix[i-1];
        }

        int max = prefix[k - 1];
        for(int i=1; i <= arr.length - k; i++){
            int sum = prefix[i+k - 1] - prefix[i-1];
            if(sum > max) max = sum;
        }
        return max;
    }

    // Here i used sliding window concept where i consider the first sum of subarray k
    // Then i traverse from second subarray where I add next element and remove the prvious one
    // This is how liding window work 
    static int maxSum2(int[] arr, int k){
        int max = 0;
        int sum = 0;
        for(int i=0; i < k; i++){
            sum += arr[i];
        }
        max = sum;
        for(int i=1; i <= arr.length-k; i++){
            sum = sum + arr[i+k -1] - arr[i-1];
            if(sum > max) max = sum;
        }
        return max;
    }

    // But this is the actual structure of the Sliding window code
    static int maxSum3(int[] arr, int k){
        int i=0;
        int j=0;
        int sum = 0;
        int max = 0;

        while(j < arr.length){
            // The first part is do any calculation on every new elemnet
            sum += arr[j];

            // The second pasrt is used to get the first window size then we just need to maintain it
            if(j - i + 1 < k) j++;
            else{
                // Here after getting the window size we maintain it
                // The first part is to find any ans from the current window
                if(sum > max ) max = sum;

                // The second part is used to remove the first element from the calculation before sliding the window
                sum -= arr[i];

                // Here we slide the window by increasing the index of start and end pointer 
                i++;
                j++;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,5,2,9,7,1};
        int k = 3;
        System.out.println(maxSum(arr, k));
        System.out.println(maxSum2(arr, k));
        System.out.println(maxSum3(arr, k));
    }
}
