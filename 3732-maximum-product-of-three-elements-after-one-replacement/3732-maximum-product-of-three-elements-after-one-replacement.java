class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long max=1;
        long product1=Math.abs((long)nums[0]*nums[1]);
        long product2=Math.abs((long)nums[0]*nums[nums.length-1]);
        long product3=Math.abs((long)nums[nums.length-1]*nums[nums.length-2]);
        max=Math.max(Math.max(product1,product2),product3);
        return max<0?max*(long)Math.pow(10,5)*(-1):max*(long)Math.pow(10,5);
    }
}