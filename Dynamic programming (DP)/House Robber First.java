// recursion 
class Solution {

    private int maxMoney(int[] arr, int house){
     
        if(house == 0) return arr[0];

        if(house < 0) return 0;

        return Math.max(arr[house] + maxMoney(arr, house - 2) , maxMoney(arr, house - 1));
    }

    public int rob(int[] nums) {
        
        return maxMoney(nums, nums.length - 1);
    }
}
//-------------------------top down
class Solution {

    private int maxMoney(int[] arr, int house, int[] DP){
     
        if(house == 0) return arr[0];

        if(house < 0) return 0;
        
        if(DP[house] != -1) return DP[house];

        DP[house] = Math.max(arr[house] + maxMoney(arr, house - 2, DP) , maxMoney(arr, house - 1, DP));
        
        return DP[house];
    }

    public int rob(int[] nums) {
        
        int[] DP = new int[nums.length];

        Arrays.fill(DP, -1);

        return maxMoney(nums, nums.length - 1, DP);
    }
}
//---------- bottom up
class Solution {

    private int maxMoney(int[] arr){
       
       int n = arr.length;

       if(n == 0) return 0;
       if(n == 1) return arr[0];
       
       int[] DP = new int[n];

       DP[0] = arr[0];
       DP[1] = Math.max(arr[0], arr[1]);

       for(int i = 2; i <= n - 1; i++){
         
         DP[i] = Math.max(arr[i] + DP[i - 2], DP[i - 1]);
       }

       return DP[n - 1];
    }

    public int rob(int[] nums) {
        
        return maxMoney(nums);
    }
}
// space optimization 

