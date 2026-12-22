class Solution {
    List<List<Integer>> res= new ArrayList<>();

    public void backtrack(int [] nums, boolean [] used, List<Integer> cur){
        if(cur.size()==nums.length){
                           res.add(new ArrayList<>(cur));
                            return;

        }
                for(int i=0;i<nums.length;i++){
                    if(used[i]) continue;
                    cur.add(nums[i]);
                    used[i]=true;
                  backtrack(nums,used,cur);
                  used[i]=false;
cur.remove(cur.size()-1);
                    
                }

    }
    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums,new boolean [nums.length],new ArrayList<>());
        return res;
    }
}
