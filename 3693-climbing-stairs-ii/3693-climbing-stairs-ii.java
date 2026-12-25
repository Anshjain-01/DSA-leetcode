class Solution {
    public int climbStairs(int n, int[] costs) {
         int[] dp=new int[n+1];
         Arrays.fill(dp,-1);
         return helper(n,costs,dp);
    }
    public int helper(int i,int[] costs,int[] dp){
          if(i==0)return 0;
          int ans=Integer.MAX_VALUE;

          if(dp[i]!=-1)return dp[i];

          ans=Math.min(ans,helper(i-1,costs,dp)+costs[i-1]+1);
          if(i>=2)ans=Math.min(ans,helper(i-2,costs,dp)+costs[i-1]+4);
          if(i>=3)ans=Math.min(ans,helper(i-3,costs,dp)+costs[i-1]+9);
          return dp[i]=ans;
    }
}