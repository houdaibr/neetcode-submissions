
class Solution {
    
    Set<List<Integer>> res= new HashSet<>();
    public void backtrack(int [] nums, int target, List<Integer> current,int start, int s){
        Arrays.sort(nums);
          if(s>target){
            return;
         }

         if(s==target){
            res.add(new ArrayList<>(current));
            return;
         }
         for(int i=start ;i<nums.length;i++){
            
            if(i>start && nums[i]==nums[i-1]){
                continue;
            }
            if(s+nums[i]>target){
                break;
            }
            current.add(nums[i]);
            backtrack(nums,target,current,i+1,s+nums[i]);
            current.remove(current.size()-1);

         }
    }
     public List<List<Integer>> combinationSum2(int[] candidates, int target) { 

        backtrack(candidates,target,new ArrayList<>(),0,0);
        return new ArrayList<>(res);
        
    }
}

