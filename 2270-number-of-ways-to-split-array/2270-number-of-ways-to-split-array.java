class Solution {
    public int waysToSplitArray(int[] nums) {
        long[] ps=new long[nums.length];
        ps[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            ps[i]=ps[i-1]+nums[i];
        }
        int count=0;
        for(int i=0;i<nums.length-1;i++){
            long leftsum=ps[i];
            long rightsum=ps[nums.length-1]-ps[i];
            if(leftsum>=rightsum){
                count++;
            }
        }
        return count;
    }
}