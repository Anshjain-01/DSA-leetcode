class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int start=0;
        int ans=0;
        int prev=0;
        int count=0;
        for(int end=0;end<nums.length;end++){
            if(nums[end]%2!=0){
                count++;
                prev=0;
            }
            while(count==k){
                prev++;
                if(nums[start]%2!=0){
                   count--;
                }
              start++;
            }
            ans+=prev;
        }
        return ans;
    }
}