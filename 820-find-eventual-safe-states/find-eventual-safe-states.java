class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int inde[]=new int [n];
        for(int i=0;i<n;i++){
            for( int ele:graph[i]){
                adj.get(ele).add(i);
                inde[i]++;
            }
        
        }
        //for(int i=0;i<n;i++){
         
        //}
        List<Integer> ans=new ArrayList<>();
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(inde[i]==0) q.add(i);

        }
        while(!q.isEmpty()){
            int node=q.poll();
            ans.add(node);
            for(int ele:adj.get(node)){
                inde[ele]--;
                if(inde[ele]==0) q.add(ele); 
            }
        }
        Collections.sort(ans);
      return ans;
        
    }
}