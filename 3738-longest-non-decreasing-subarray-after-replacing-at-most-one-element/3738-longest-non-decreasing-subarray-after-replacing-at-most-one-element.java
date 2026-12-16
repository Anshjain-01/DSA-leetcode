class Solution {
    public int longestSubarray(int[] nums) {
        if(nums.length<2)return 1;
        int ans=0;
       int[] pref=new int[nums.length];
       pref[0]=1;
       for(int i=1;i<nums.length;i++){
        if(nums[i-1]<=nums[i])pref[i]=pref[i-1]+1;
        else pref[i]=1;
        ans=Math.max(pref[i],ans);
       }
       int[] suff=new int[nums.length];
       suff[suff.length-1]=1;
       for(int i=nums.length-2;i>=0;i--){
        if(nums[i]<=nums[i+1])suff[i]=suff[i+1]+1;
        else suff[i]=1;
       }
       for(int i=0;i<nums.length;i++){
        if(i==0)ans=Math.max(ans,suff[i+1]+1);
        else if(i==nums.length-1)ans=Math.max(ans,1+pref[i-1]);
        else{
            if(nums[i-1]<=nums[i+1])ans=Math.max(ans,1+pref[i-1]+suff[i+1]);
            else{
                ans=Math.max(ans,1+pref[i-1]);
                ans=Math.max(ans,1+suff[i+1]);
            }
        }
       }
       return ans;
    }
}