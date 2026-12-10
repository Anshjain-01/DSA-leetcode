class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
           map.put(nums[i],i);
        }
       for(int i=0;i<operations.length;i++){
            int num1=operations[i][0];
            int num2=operations[i][1];
            if(map.containsKey(num1)){
                     map.put(num2,map.get(num1));
                     map.remove(num1);
            }
       }
       for(Map.Entry<Integer,Integer> e:map.entrySet()){
             nums[e.getValue()]=e.getKey();
       }
        return nums;
    }
}