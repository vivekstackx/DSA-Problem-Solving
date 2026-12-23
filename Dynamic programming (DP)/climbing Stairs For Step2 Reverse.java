// recusion 
class Solution {
    
    private int climbing(int stair){
       
         if(stair == 0) return 1;
         if(stair < 0) return 0;

         return climbing(stair - 1) + climbing(stair - 2);
    }

    public int climbStairs(int n) {
        
        return climbing(n);
    }
}

//------------------------------
