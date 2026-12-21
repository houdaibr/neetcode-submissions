class Solution {
    public int sum(List<Integer> l){
        int s=0;
        for(int n:l){
            s+=n;
        }
        return s;
    }
    List<List<Integer>> res= new ArrayList<>();
    public void backtrack(int [] nums, int target, List<Integer> s,int start){
          if(sum(s)>target){
            return;
         }

         if(sum(s)==target){
            res.add(new ArrayList<>(s));
            return;
         }
         for(int i=start ;i<nums.length;i++){
            s.add(nums[i]);
            backtrack(nums,target,s,i);
            s.remove(s.size()-1);

         }
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) { 

        backtrack(nums,target,new ArrayList<>(),0);
        return res;
        
    }
}
