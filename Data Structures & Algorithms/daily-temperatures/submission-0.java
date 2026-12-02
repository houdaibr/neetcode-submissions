class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n= temperatures.length;
        int [] res= new int [n];
        Deque<Integer> idx= new ArrayDeque<>();

        res[n-1]=0;
        for(int i=0;i<n;i++){
         
          while(!idx.isEmpty() && temperatures[i]>temperatures[idx.peek()]){
            res[idx.peek()]=i-idx.peek();
           idx.pop();

          }
              idx.push(i);
           

            
        }
        return res;
   }
}
