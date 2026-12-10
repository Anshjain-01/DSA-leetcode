class Solution {
    public int firstMissingPositive(int[] nums) {
        for(int i=0;i<nums.length;i++){
            while(true){
                int v=nums[i];
                if(v<1 || v>nums.length)break;
                int og=v-1;
                if(nums[og]==v)break;
                nums[i]=nums[og];
                nums[og]=v;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=i+1)return i+1;
        }
        return nums.length+1;
    }
}