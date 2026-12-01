import java.util.List; 
import java.util.ArrayList; 

class Solution {

    private void helper(int[] nums , boolean[] visited, List<Integer> subset, List<List<Integer>> ans){
       
           if(subset.size() == nums.length){
             // valid permutation
             ans.add(new ArrayList<>(subset));
             return; 
           }

           for(int i = 0; i < nums.length; i++){
              
                if(!visited[i]){
                  visited[i] = true; 
                  subset.add(nums[i]);
                  
                  helper(nums, visited, subset, ans);
                  visited[i] = false; // reset 
                  subset.remove(subset.size() - 1);
                }
           }
    }

    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> ans = new ArrayList<>(); 

        boolean[] visited = new boolean[nums.length]; 
        List<Integer> subset = new ArrayList<>(); 
       
        helper(nums , visited , subset, ans);
      
        return ans;
    }
}


class Main{
  public static void main(String[] args){
    
    int[] arr = new int[]{1, 2,3}; 

    List<List<Integer>> ans = new Solution().permute(arr); 

    System.out.println(ans); 

  }
}
