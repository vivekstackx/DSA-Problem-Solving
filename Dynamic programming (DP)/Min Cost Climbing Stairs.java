// recusion 
class Solution {

    private int minCost(int stair, int n , int[] cost){
        
           if(stair >= n) return 0;

        return cost[stair] + Math.min(minCost(stair + 1, n, cost), minCost(stair + 2, n, cost));
    }

    public int minCostClimbingStairs(int[] cost) {
        
        int startFromZero = minCost(0, cost.length, cost);
        int startFromOne =  minCost(1, cost.length, cost);

        return Math.min(startFromZero, startFromOne);
    }
}
//------------------
