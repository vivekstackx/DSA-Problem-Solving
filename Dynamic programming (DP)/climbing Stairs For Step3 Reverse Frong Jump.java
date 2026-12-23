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
