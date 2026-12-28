class Solution {
    public int repeatedStringMatch(String a, String b) {
        if(b.length()==0)return 0;
        int bl=b.length();
        int al=a.length();
        StringBuilder sb=new StringBuilder();
        int count=0;
        while(true){
            String temp=sb.toString();
            if(temp.indexOf(b)!=-1)return count;
            sb.append(a);
            count++;
            if(temp.length()>al+bl)return -1;
        }  
    }
}