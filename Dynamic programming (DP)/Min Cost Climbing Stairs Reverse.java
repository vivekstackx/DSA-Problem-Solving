// recursion
class Solution {
    
    private int minCost(int stair, int[] cost){
      
        if(stair <= 1) return 0;

        return Math.min(minCost(stair - 1, cost) + cost[stair - 1] , minCost(stair - 2, cost) + cost[stair - 2]);
    }

    public int minCostClimbingStairs(int[] cost) {
        
        return minCost(cost.length , cost);
    }
}
//---------------
