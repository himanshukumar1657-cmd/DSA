class Solution {
    
    public int[] findOrder(int numCourses, int[][] prerequisites){
        int n = numCourses;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int inoder[]=new int[n];
        for(int i=0;i<prerequisites.length;i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];
            adj.get(b).add(a);
            inoder[a]++;
        }
        Queue<Integer> q=new LinkedList<>();
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(inoder[i]==0){
                q.add(i);
            }
            }
            while(!q.isEmpty()){
                int node=q.poll();
                ans.add(node);
                for(int ele:adj.get(node)){
                    inoder[ele]--;
                    if(inoder[ele]==0) q.add(ele);
                }
            }
            int [] resul=new int[n];
            for(int i=0;i<ans.size();i++){
               resul[i]=ans.get(i);
            }
            if(ans.size()!=n){
                return new int[0];
            }
            else{
                return resul;
            }





        
    }
}