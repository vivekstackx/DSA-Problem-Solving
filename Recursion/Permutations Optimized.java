import java.util.List; 
import java.util.ArrayList; 

class Solution {
 
    private void swap(int[] arr , int a , int b){
        
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp; 
    }
    
    private void helper(int[] nums , int position, List<List<Integer>> ans){
        
           if(position == nums.length ){
             // valid permutation
             List<Integer> list = new ArrayList<>();

             for(int data : nums){
                list.add(data);
             }
             ans.add(list);
             return;
           }

           for(int i = position; i < nums.length; i++){
             
               swap(nums , position , i);
               helper(nums , position + 1 , ans);
               swap(nums , position , i); // reset
           }
    }

    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> ans = new ArrayList<>(); 
       
         helper(nums , 0, ans);
        
       return ans; 
    }
}

class Main{
  public static void main(String[] args){
    
    int[] arr = new int[]{1, 2, 3}; 

    List<List<Integer>> ans = new Solution().permute(arr); 

    System.out.println(ans); 

  }
}
