class Solution {
    
    private static boolean isSubsetExit(int[] arr , int index , int target){
      
        if(target == 0) return true; 
        
        if(index == arr.length || target < 0) return false;
        
        // included
        boolean left = isSubsetExit(arr , index + 1  , target - arr[index]);
        if(left) return true; 
        
        // Not included
        boolean right = isSubsetExit(arr , index + 1 , target); 
        if(right) return true;
        
        return false; 
    }
    
    static boolean isSubsetSum(int arr[], int sum) {
        
         return isSubsetExit(arr , 0 , sum); 
    }
}
