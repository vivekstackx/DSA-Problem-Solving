class Solution {
     
    private void swap(int[] nums , int a , int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp; 
    }
    private void helper(int[] nums , List<List<Integer>> ans , int position){
       
         if(position == nums.length){
            // valid unique permutation 
            List<Integer> permutation = new ArrayList<>(); 
            for(int data : nums){
                permutation.add(data); 
            }
            ans.add(permutation); 
            return;
         }
         
         boolean[] visited = new boolean[21]; 
         
         for(int i = position; i < nums.length; i++){

               if(!visited[nums[i]  + 10]){
                 visited[nums[i] + 10] = true; 
                 swap(nums, position , i);
                 helper(nums , ans , position + 1); 
                 swap(nums , position , i);
               }
         }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
         
         List<List<Integer>> ans = new ArrayList<>(); 

         helper(nums, ans, 0);

         return ans; 
    } 
}
