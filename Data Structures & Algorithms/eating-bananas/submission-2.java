class Solution {
    public boolean canFinish(int [] piles, int h,int k){
        long hours=0;
        for(int p:piles){
            if(p%k==0){
         hours+=(p/k);

            }else{
                         hours+=(p/k)+1;

            }
        }
        
        
        return hours<=h ;}
    public int minEatingSpeed(int[] piles, int h) {
       
        int left=1;
        int max=0;
          for(int p:piles){
           max=Math.max(p,max);
        }
        int right=max;
        while(left<=right){
            int mid= (left+right)/2;
            if(canFinish(piles,h,mid)){
                right=mid-1;
            }else {
           left=mid+1;
            }
        }
        return left;
        
    }
}
