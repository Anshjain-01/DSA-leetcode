class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if((long)(m*k)>bloomDay.length)return -1;
        
        int minDay=Integer.MAX_VALUE;
        int maxDay=Integer.MIN_VALUE;
        
        for(int i=0;i<bloomDay.length;i++){
            minDay=Math.min(minDay,bloomDay[i]);
            maxDay=Math.max(maxDay,bloomDay[i]);
        }
        int ans=-1;
        while(minDay<=maxDay){
            int mid=minDay+(maxDay-minDay)/2;
            if(helper(bloomDay,m,k,mid)){
                ans=mid;
                maxDay=mid-1;
            }else{
                minDay=mid+1;
            }
        }
        return ans;
    }
    public boolean helper(int[]  bloomDay,int m,int k,int mid){
        int count=0;
        int b=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                count++;
                if(count==k){
                    b++;
                    count=0;
                }
            }else{
                count=0;
            }
        }
        return b>=m;
    }
}