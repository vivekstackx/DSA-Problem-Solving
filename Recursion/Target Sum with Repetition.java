class Solution{
 
   private int helper(int[] arr , int index , int target){
       
       if(target == 0) return 1;

       if(target < 0 || index == arr.length) return 0;

       // inlcuded
       int left = helper(arr, index, target - arr[index]);
       // not inlcuded
       int right = helper(arr , index + 1, target);

       return left + right;
   }

   int targetSum(int[] arr , int target){
      return helper(arr , 0, target);
   }
   
}

public class Main {
    public static void main(String[] args) {
      
      int[] arr = new int[]{2, 3, 4};
      int target = 6;

      System.out.println(new Solution().targetSum(arr , target));
    }
}
