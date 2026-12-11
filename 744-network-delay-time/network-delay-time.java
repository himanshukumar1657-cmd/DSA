class Pair implements Comparable<Pair>{
    int node;
    int time;
    Pair(int node,int time){
        this.node=node;
        this.time=time;
    }
    public int compareTo(Pair p){
        if(this.time==p.time) return this.node-p.node;
        return this.time-p.time;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Pair>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());

        }
        for(int i=0;i<times.length;i++){
            int u=times[i][0];
            int v=times[i][1];
            int time=times[i][2];
            adj.get(u).add(new Pair(v,time));
        }
        int [] ans=new int[n+1];
        Arrays.fill(ans,Integer.MAX_VALUE);
        ans[k]=0;
        PriorityQueue<Pair> q=new PriorityQueue<>();
        q.add(new Pair(k,0));
        while(q.size()>0){
            Pair top=q.poll();
             int node=top.node;
             int time=top.time;
             if(time>ans[node]) continue;
            for(Pair p:adj.get(node)){
                int totaltime=top.time + p.time;
                if(totaltime<ans[p.node]){
                    ans[p.node]=totaltime;
                    q.add(new Pair(p.node,totaltime));
                }

            }
        }
        int max=Integer.MIN_VALUE;
        for(int i=1 ;i<=n;i++){
            if(ans[i]==Integer.MAX_VALUE){
                return -1;
            }
            max=Math.max(max,ans[i]);     
        }
         return max;
        
    }
}