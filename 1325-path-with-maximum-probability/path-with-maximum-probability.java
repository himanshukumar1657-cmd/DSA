class Pair implements Comparable<Pair>{
    int node;
   double time;
   Pair(int node, double time){
        this.node=node;
        this.time=time;
    }
    public int compareTo(Pair p){
    return Double.compare(this.time,p.time);
}
}
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end)  {
        List<List<Pair>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());

        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
           adj.get(u).add(new Pair(v, succProb[i]));
           adj.get(v).add(new Pair(u, succProb[i]));
        }
       double[] ans = new double[n];
       Arrays.fill(ans, 0.0);
        ans[start]=1;
        PriorityQueue<Pair> q=new PriorityQueue<>(Collections.reverseOrder());
        q.add(new Pair(start,1.0));
        while(q.size()>0){
            Pair top=q.poll();
             int node=top.node;
             double time=top.time;
             if(time<ans[node]) continue;
            for(Pair p:adj.get(node)){
                double totaltime=top.time * p.time;
                if(totaltime >ans[p.node]){
                    ans[p.node]=totaltime;
                    q.add(new Pair(p.node,totaltime));
                }

            }
        }
        
         return ans[end];
        
    }
}