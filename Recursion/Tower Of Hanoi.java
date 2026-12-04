class Solution {
    
    private void toh(int n , int source, int helper, int des){
        
        if(n == 1){
            System.out.println("move disk "+ n + " from rod " + source + " to rod " + des);
            return;
        }
        
        //transger n disk from one rod to other rod
          toh(n - 1 , source, des, helper);
         System.out.println("move disk "+ n + " from rod " + source + " to rod " + des);
          toh(n - 1 , helper , source , des); 
        
    }
    
    public int towerOfHanoi(int n, int source, int helper, int dest) {
        // code here
        toh(n , source , helper , dest);
       
       return (int)Math.pow(2, n) - 1;
    }
}


class Main{
  public static void main(String[] args){

    int n = 4; 
    int source = 1; 
    int helper = 2; 
    int dest = 3; 

    int steps = new Solution().towerOfHanoi(n, source, helper , dest);
    
     System.out.println(); 
     System.out.println("Total Steps : " + steps); 

   }
}
