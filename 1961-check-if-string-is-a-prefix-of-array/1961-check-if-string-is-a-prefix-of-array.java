class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans="";
        for(int i=0;i<words.length;i++){
            String ch=words[i];
            ans=ans+ch;
            if(ans.equals(s))return true;
            if(ans.length()>s.length())return false;
        }
        return false;
    }
}