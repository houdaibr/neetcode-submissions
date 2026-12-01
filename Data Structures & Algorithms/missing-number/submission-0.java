class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int n=nums.length;
          for(int i=0;i<n;i++){
            sum+=nums[i];
          }
          int actual=0;
          for(int i=1;i<=nums.length;i++){
            actual+=i;
          }
          return actual-sum;
    }
}
