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
//------------------------------------------

