class Solution {

    private static int climbing(int stair, int n){
      
        if(n == 0) return 0;
        if(stair == n) return 1;
        if(stair > n) return 0;
        
        return climbing(stair + 1, n) + climbing(stair + 2, n) + climbing(stair + 3 , n);
        
    }
    
    static int countWays(int n) {
        
        return climbing(0, n);
    }
}

//------------------------------
class Solution {

    private static int climbing(int stair, int n, int[] DP){
      
        if(n == 0) return 0;
        if(stair == n) return 1;
        if(stair > n) return 0;
        
        if(DP[stair] != -1) return DP[stair];
        
        DP[stair] = climbing(stair + 1, n , DP) + climbing(stair + 2, n, DP) + climbing(stair + 3 , n, DP);
        
        return DP[stair];
    }
    
    static int countWays(int n) {
        
        int[] DP = new int[n];
        Arrays.fill(DP , -1);
        
        return climbing(0, n, DP);
    }
}

//----------------------
