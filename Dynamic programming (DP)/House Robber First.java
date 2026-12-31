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
