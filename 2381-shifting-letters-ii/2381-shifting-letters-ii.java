class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int[] ps=new int[s.length()];
        for(int i=0;i<shifts.length;i++){
            int start=shifts[i][0];
            int end=shifts[i][1];
            int aw=shifts[i][2]==0?-1:1;
            for(int j=start;j<=end;j++){
                ps[j]+=aw;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<ps.length;i++){
            char ch=s.charAt(i);
            int oldIndex=ch-'a';
            int shift=ps[i]%26;
            int newIndex=(oldIndex+shift+26)%26;
            char result=(char)('a'+newIndex);
            sb.append(result);
        }
        return sb.toString();
    }
}