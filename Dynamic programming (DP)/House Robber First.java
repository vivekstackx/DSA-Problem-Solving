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
//-------------------------
