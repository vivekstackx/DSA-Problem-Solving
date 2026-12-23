class Solution {

    private int climbing(int stair, int n){
        
         if(n == 0) return 0;
         if(stair == n) return 1;
         if(stair > n) return 0;
        
         return climbing(stair + 1 , n) + climbing(stair + 2 , n);
    }

    public int climbStairs(int n) {
        
        return climbing(0 , n);
    }
}
//----------------------------------------- top down
class Solution {

    private int climbing(int stair, int n , int[] DP){
        
         if(n == 0) return 0;
         if(stair == n) return 1;
         if(stair > n) return 0;

         if(DP[stair] != -1) return DP[stair];
        
         DP[stair] = climbing(stair + 1 , n , DP) + climbing(stair + 2 , n , DP);
         
         return DP[stair];
    }

    public int climbStairs(int n) {
        
        int[] DP = new int[n];
        Arrays.fill(DP, -1);

        return climbing(0 , n , DP);
    }
}
//---------------------------------------- bottom up
class Solution {

    private int climbing(int stair){
      
       if(stair == 0) return 0;

       int[] DP = new int[stair + 1];

       DP[stair] = 1;
       DP[stair - 1] = 1;

       for(int i = stair - 2; i >= 0; i--){
        DP[i] = DP[i + 1] + DP[i + 2];
       }

       return DP[0];
    }

    public int climbStairs(int n) {
               
        return climbing(n);
    }
}
//------------------------------- space optimization 
class Solution {

    private int climbing(int stair){
      
        if(stair == 0) return 0;

        int[] DP = new int[3];
        
        DP[0] = 1;
        DP[1] = 1;

         while(stair > 1){

            DP[2] = DP[1];
            DP[1] = DP[0];
            DP[0] = DP[1] + DP[2];

            stair--;
         }

         return DP[0];
        
    }

    public int climbStairs(int n) {
               
        return climbing(n);
    }
}
