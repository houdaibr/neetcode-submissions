class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Deque<Double> dq= new ArrayDeque<>();
        int n= position.length;
        int [] [] sorted= new int [n] [2];
        for(int i=0;i<n;i++){
            sorted[i]= new int []{position[i],speed[i]};
        }
        Arrays.sort(sorted,(a,b)->  Integer.compare(b[0],a[0]));
         for(int [] s: sorted){
            double time=(double)(target-s[0])/s[1];
            if(dq.isEmpty()){
                dq.push(time);
            } 
             else if(time>dq.peek()){
                dq.push(time);
            }
         }
         return dq.size();
        
    }
}
