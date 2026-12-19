class Solution {
    public int countPrefixes(String[] words, String s) {
        int count=0;
        for(int i=0;i<words.length;i++){
            String ch=words[i];
            if(s.indexOf(ch)==0)count++;
        }
        return count;
    }
}