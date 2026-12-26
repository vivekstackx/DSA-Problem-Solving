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
//---------------TOP DOWN
class Solution {
    
    private int minCost(int stair, int[] cost, int[] DP){
      
        if(stair <= 1) return 0;
        
        if(DP[stair] != -1) return DP[stair];

        DP[stair] = Math.min(minCost(stair - 1, cost, DP) + cost[stair - 1] , minCost(stair - 2, cost, DP) + cost[stair - 2]);

        return DP[stair];
    }

    public int minCostClimbingStairs(int[] cost) {
        
        int[] DP = new int[cost.length + 1];

        Arrays.fill(DP , -1);

        return minCost(cost.length , cost, DP);
    }
}
//-------------- bottom up
class Solution {

    private int minCost(int n, int[] cost){
       
        int[] DP = new int[n + 1];

        DP[0] = 0;
        DP[1] = 0;

       for(int i = 2; i <= n; i++){
          
          DP[i] = Math.min(DP[i - 1] + cost[i - 1], DP[i - 2] + cost[i - 2]);
       }

       return DP[n];
    }

    public int minCostClimbingStairs(int[] cost) {
        
        return minCost(cost.length , cost);

    }
}
//---------- space otpimazion
class Solution {

    private int minCost(int n, int[] cost){
       
         int[] DP = new int[3];

         DP[1] = 0;
         DP[2] = 0;

         for(int i = 2; i <= n; i++){

            DP[0] = DP[1];
            DP[1] = DP[2];

            DP[2] = Math.min(DP[0] + cost[i - 2] , DP[1] + cost[i - 1]);
         }

         return DP[2];
    }

    public int minCostClimbingStairs(int[] cost) {
        
        return minCost(cost.length, cost);
    }
}
