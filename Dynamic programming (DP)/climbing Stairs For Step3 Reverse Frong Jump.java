// recusion 
class Solution {

    private static int climbing(int stair){
      
        if(stair == 0) return 1;
        if(stair < 0) return 0;
        
        return climbing(stair - 1) + climbing(stair - 2) + climbing(stair - 3);
        
    }
    
    static int countWays(int n) {
        
        return climbing(n);
    }
}
//----------
class Solution {

    private static int climbing(int stair, int[] DP){
      
        if(stair == 0) return 1;
        if(stair < 0) return 0;
        
        if(DP[stair] != -1) return DP[stair];
        
        DP[stair] = climbing(stair - 1, DP) + climbing(stair - 2, DP) + climbing(stair - 3, DP);
        
        return DP[stair]; 
    }
    
    static int countWays(int n) {
        
        int[] DP = new int[n + 1];
        
        Arrays.fill(DP, -1);
        
        return climbing(n, DP);
    }
}
//------------------------------------

