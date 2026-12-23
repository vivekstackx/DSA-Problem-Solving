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
class Solution {

 private static int climbing(int stair){
   
     if(stair == 0) return 0;
     if(stair == 1) return 1;
     
     int[] DP = new int[stair + 1];
     
     DP[0] = 1;
     DP[1] = 1;
     DP[2] = 2;
     
     for(int i = 3; i <= stair; i++){
         
         DP[i] = DP[i - 1] + DP[i - 2] + DP[i - 3];
     }
     
     return DP[stair];
 }
 
    static int countWays(int n) {
        
        return climbing(n);
    }
}
//--------------------------------


