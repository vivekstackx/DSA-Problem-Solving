// this code generate TLE. this will be Optimized using dynamic programming (DP).

class Solution {
    
    private static int helper(int[] arr , int index, int sum , int target){
          
          // valid subsequence 
          if(index == arr.length){
              return sum == target ? 1 : 0;
          }
          
          // inlcuded
          int left = helper(arr , index + 1, sum + arr[index] , target);
          
          // not included
          int right = helper(arr, index + 1, sum , target);
          
          return left + right;
    }
    
    static int perfectSum(int[] arr, int target) {
        
        return helper(arr , 0, 0, target);
        
    }
}
