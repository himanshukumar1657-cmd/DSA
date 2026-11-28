class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int st=0;
        int countzero=0;
        int lonlen=0;
        for(int end=0;end<n;end++){
         if(nums[end]==0) countzero++;
         while(countzero>k){
            if(nums[st]==0) countzero--;
            st++;
            }
            lonlen=Math.max(lonlen,end-st+1);
        }
        return lonlen;
        
    }
}