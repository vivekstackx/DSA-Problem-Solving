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
