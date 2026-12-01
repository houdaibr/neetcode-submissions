class Solution {
    public int longestConsecutive(int[] nums) {
        int max=0;
        Set<Integer> set = Arrays.stream(nums)
                         .boxed()
                         .collect(Collectors.toSet());
        for(int  i=0;i<nums.length;i++){
            if(!set.contains(nums[i]-1)){
               int j=1;
               int count=1;
               while( set.contains(nums[i]+j)){
                count++;
                j++;

               }
               max=Math.max(count,max);
                
            }
            
        }
        return max;
        
    }
}
