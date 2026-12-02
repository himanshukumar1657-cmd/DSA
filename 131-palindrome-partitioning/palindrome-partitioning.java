class Solution {
    public boolean isPalindrom(String str,int i,int idx){
        int low=idx;
        int high=i;
        while(low<high){
            if(str.charAt(low)!=str.charAt(high)) return false;
            low++;
            high--;
        }
        return true;

    }
    public void partitionfun(String s,List<List<String>> ans ,int idx,List<String>ans1){
        if(idx==s.length()){
               ans.add(new ArrayList<>(ans1));
                return;
        }
        for(int i=idx;i<s.length();i++){

       if(isPalindrom(s,i,idx)){
                ans1.add(s.substring(idx,i+1));
                partitionfun(s,ans,i+1,ans1);
                ans1.remove(ans1.size()-1);

            }


        }

      
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        List<String>ans1=new ArrayList<>();
        partitionfun(s,ans,0,ans1);
        return ans;
        
    }
}