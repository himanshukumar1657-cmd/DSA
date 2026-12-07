class Solution {
     boolean ans=true;
    public void bfs(int[][]graph,int i,int vis[]){

        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        vis[i]=1;
        while(!q.isEmpty()){
            int node=q.poll();
            int color=vis[node];
            for(int ele:graph[node]){
                if(vis[ele]==color){
                    ans=false;
                    return ;
                }
                if(vis[ele]==-1){
                 q.add(ele);
                 vis[ele]=1-color;
                }
                

            }

        }


    }
    public boolean isBipartite(int[][] graph) {
       int n=graph.length;
       int vis[]=new int[n];
       Arrays.fill(vis,-1);
         for(int i=0;i<n;i++){
            if(vis[i]==-1){
                bfs(graph,i,vis);
            }


         }
         return ans;    
    }
}