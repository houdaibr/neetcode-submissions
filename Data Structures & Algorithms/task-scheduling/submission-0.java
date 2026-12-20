class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character,Integer> map= new HashMap<>();
       PriorityQueue<Integer> p= new PriorityQueue<>((a,b)->b-a);

        for(char c: tasks){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(int freq:map.values()){
            p.offer(freq);
        }
        Queue<int[]> q= new ArrayDeque<>();
        int time=0;
        while(!p.isEmpty() || !q.isEmpty()){

            while(!q.isEmpty() && q.peek()[0]<=time){
                int [] task=q.poll();
                p.offer(task[1]);
            }
            
            if(!p.isEmpty()){
                int freq=p.poll();
                freq--;
                 if(freq>0){
           q.offer(new int []{time+n+1,freq});
            }
                
            }
           
            time++;

            
        }
        return time;
        
    }
}
