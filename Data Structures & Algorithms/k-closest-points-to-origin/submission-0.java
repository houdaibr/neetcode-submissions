class Solution {
    class Pair{
        int d;
        int []  cord;
        Pair(int d, int [] cord){
            this.d=d;
            this.cord=cord;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        
    PriorityQueue<Pair> pq= new PriorityQueue<>((p,q)->q.d-p.d);
    for(int [] p :points){
        int d=p[0]*p[0]+p[1]*p[1];
        pq.offer(new Pair(d,p));
        if(pq.size()>k){
            pq.poll();

        }
    }
    int [][] res= new int [k][2];
    int i=0;
    while(!pq.isEmpty()){
        res[i++]=pq.poll().cord;
    }
    return res;
    }

}
