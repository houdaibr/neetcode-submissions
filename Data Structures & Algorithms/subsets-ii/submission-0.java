class Solution {
    List<List<Integer>> res= new ArrayList<>();
    public void backtrack(int [] nums, List<Integer> cur,int start){
        Arrays.sort(nums);
        res.add(new ArrayList<>(cur));
        for(int i=start;i<nums.length;i++){
            if(i>start && nums[i]==nums[i-1]){
                continue;
            }
              cur.add(nums[i]);
              backtrack(nums,cur,i+1);
              cur.remove(cur.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        backtrack(nums,new ArrayList<>(),0);
        return res;
    }
}
