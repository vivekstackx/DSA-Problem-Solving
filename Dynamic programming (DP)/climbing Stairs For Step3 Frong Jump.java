// recusion 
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

//------------------------------ top down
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

//---------------------- bottom up
class Solution {

    private static int climbing(int stair){
      
         if(stair == 1) return 1;
         if(stair == 2) return 2;
         
         int[] DP = new int[stair];
         
         DP[stair - 1] = 1;
         DP[stair - 2] = 2;
         DP[stair - 3] = 4;
         
         for(int i = stair - 4; i >= 0; i--){
             
             DP[i] = DP[i + 1] + DP[i + 2] + DP[i + 3];
         }
         
         return DP[0];
    }
    
    static int countWays(int n) {
        
       return climbing(n);
    }
}

//----------------------- space optmiazaion 

