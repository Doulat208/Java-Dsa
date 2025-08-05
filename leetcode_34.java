public class leetcode_34 {

        public static void main(String_example[] args) {
            int[] arr ={1,2,2,3,3,3,4,4,5};
            System.out.println(searchRange(arr, 3));

        }
        public static int[] searchRange(int[] nums, int target) {
            int start = 0;
            int end = nums.length-1;
            int[] res = {-1,-1};
    
            if(nums.length == 0){
                return res;
            }
            while(start <= end){
                int mid = start + (end - start)/2;
    
                if(target == nums[mid]){
                    res[0]=res[1]=mid;
                    while(nums[mid+1] == target && mid < nums.length){
                        res[1] = mid+1;
                        mid +=1;
                    }
                    while(nums[mid-1] == target && mid >= 0){
                        res[0] = mid-1;
                        mid -=1;
                    }
                    break;
                }else if(target > nums[mid]){
                    start = mid + 1;
                }else{
                    end = mid - 1;
                }
            }
            return res;
        }
    
}
