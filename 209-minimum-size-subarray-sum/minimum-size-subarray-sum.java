class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low=0;
        int high=0;
        int n=nums.length;
        int minlen=Integer.MAX_VALUE;
        int sum=0;
        while(high<n){
             sum+=nums[high];
           
         while(sum>=target){
            minlen=Math.min(minlen,high-low+1);
            sum-=nums[low++];
         }
          high++;
        }
        return minlen==Integer.MAX_VALUE? 0: minlen;
        
    }
}