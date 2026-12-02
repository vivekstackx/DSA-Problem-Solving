// TLE

class Solution {
    
    private int helper(int[] coins, int sum ){
        
         if(sum == 0) return 1; 
        
        if(sum < 0) return 0; 
        
        int ans = 0; 
        
        for(int i = 0; i < coins.length; i++){
            
            ans = ans + count(coins , sum - coins[i]);
        }
        
        return ans; 
    }
    
    public int count(int coins[], int sum) {
        
        return helper(coins, sum); 
       
    }
}
