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
//-----------top down
class Solution {

    private int maxMoney(int house, int[] arr, boolean flag, int[] DP){
      
         if(flag){
            if(house == 1) return arr[1];
            if(house == 0) return 0;
         }
         else{
             if(house == 0) return arr[0];
             if(house < 0) return 0;
         }

         if(DP[house] != -1) return DP[house];

         DP[house] = Math.max(arr[house] + maxMoney(house - 2, arr, flag, DP), maxMoney(house - 1, arr, flag, DP));

         return DP[house];
    }

    public int rob(int[] nums) {

         int n = nums.length;

         if(n == 0) return 0;
          if(n == 1) return nums[0];
         
         int[] DP = new int[n];

         Arrays.fill(DP, -1);
         
         int a = maxMoney(n - 2, nums, false, DP);

         Arrays.fill(DP, -1);

         int b = maxMoney(n - 1, nums, true, DP);
         
        return Math.max(a , b);

    }
}
