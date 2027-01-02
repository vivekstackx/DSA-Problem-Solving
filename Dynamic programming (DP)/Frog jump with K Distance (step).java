// recursion

class Solution {
    
    private int minEnergy(int stair, int[] energy, int k){
        
        if(stair == 0) return 0;
        
        int result = Integer.MAX_VALUE;
        
        for(int i = 1; i <= k && i <= stair; i++){
            
            int x = Math.abs(energy[stair] - energy[stair - i]) + minEnergy(stair - i, energy, k);
            
            result = Math.min(result , x);
        }
        
        return result;
    }
    
    
    public int minimizeCost(int k, int arr[]) {
        
        return minEnergy(arr.length - 1, arr, k);
        
    }
}
// top down ---------

class Solution {
    
    private int minEnergy(int stair, int[] energy, int k, int[] DP){
        
        if(stair == 0) return 0;
        
        if(DP[stair] != -1) return DP[stair];
        
        
        int result = Integer.MAX_VALUE;
        
        for(int i = 1; i <= k && i <= stair; i++){
            
            int x = Math.abs(energy[stair] - energy[stair - i]) + minEnergy(stair - i, energy, k, DP);
            
            result = Math.min(result , x);
        }
        
        DP[stair] = result;
        
        return result;
    }
    
    
    public int minimizeCost(int k, int arr[]) {
        
        int[] DP = new int[arr.length];
        
        Arrays.fill(DP , -1);
        
        return minEnergy(arr.length - 1, arr, k, DP);
        
    }
}
// bottom up----------

class Solution {
    
    private int minEnergy(int k , int[] energy){
        
        int n = energy.length;
        
        int[] DP = new int[n];
        
        DP[0] = 0;
        
        int stair = 1;
        
        while(stair < n){
            
            int result = Integer.MAX_VALUE;
            
            for(int i = 1; i <= k && i <= stair; i++){
                
                int x = Math.abs(energy[stair] - energy[stair - i]) + DP[stair - i];
                
                result = Math.min(result , x);
            }
            
            DP[stair] = result;
            stair++;
        }
        
        return DP[n - 1];
    }
    
    
    public int minimizeCost(int k, int arr[]) {
        
        return minEnergy(k, arr);
        
    }
}
// ---- space optimization ----------

class Solution {
    
    
    private void helper(int stair, int k , int[] energy, int[] DP){
        
        int result = Integer.MAX_VALUE;
        
        for(int i = 1; i <= k && i <= stair; i++){
            
            int x = Math.abs(energy[stair] - energy[stair - i]) + DP[k - i];
            
            result = Math.min(result , x);
        }
        
        DP[k] = result;
        
    }
    
    
    private int minEnergy(int k, int[] energy){
     
      int[] DP = new int[k + 1];
      
      
      DP[1] = 0;
      
      int stair = 1;
      
      while(stair <= DP.length - 2){
          
          int result = Integer.MAX_VALUE;
          
          for(int i = 1; i <= k && i <= stair; i++){
              
              int x = Math.abs(energy[stair] - energy[stair - i]) + DP[stair - i + 1];
              
              result = Math.min(result , x);
          }
          
          DP[stair + 1] = result;
          stair++;
          
      }
      
      for(int i = 1; i < DP.length; i++){
          
          DP[i - 1] = DP[i];
      }
      
      stair  = k;
      
      while(stair < energy.length){
          
          helper(stair , k, energy, DP);
          
        for(int i = 1; i < DP.length; i++){
          
          DP[i - 1] = DP[i];
        }
        
        stair++;
          
      }
      
      
      
      return DP[k];
      
    }
    
    
    public int minimizeCost(int k, int arr[]) {
        
        k = Math.min(k , arr.length);
        
        return minEnergy(k, arr);
    }
}
