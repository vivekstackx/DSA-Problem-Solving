// recuison
class Solution {

    private int maxMoney(int house, int[] arr, boolean flag){
      
         if(flag){
            if(house == 1) return arr[1];
            if(house == 0) return 0;
         }
         else{
             if(house == 0) return arr[0];
             if(house < 0) return 0;
         }

         return Math.max(arr[house] + maxMoney(house - 2, arr, flag), maxMoney(house - 1, arr, flag));
    }

    public int rob(int[] nums) {

         int n = nums.length;

         if(n == 0) return 0;
         if(n == 1) return nums[0];

        return Math.max(maxMoney(n - 2, nums, false), maxMoney(n - 1, nums, true));

    }
}
