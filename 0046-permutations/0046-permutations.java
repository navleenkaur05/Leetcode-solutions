class Solution {
    
    
    public List<List<Integer>> permute(int[] nums) {
         List<List<Integer>>res = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();
    
        boolean[] used = new boolean[nums.length];
        backtrack(nums,temp,used,res);
        return res;
    }
    private void backtrack(int[] nums, List<Integer> temp,boolean[] used, List<List<Integer>> res){
        if(temp.size()==nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]) continue;
            temp.add(nums[i]);
            used[i]=true;
            backtrack(nums,temp,used,res);
            temp.remove(temp.size()-1);
            used[i]=false;
        }
        
    }
}