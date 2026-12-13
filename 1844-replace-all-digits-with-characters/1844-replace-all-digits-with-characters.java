class Solution {
    public String replaceDigits(String s) {
       StringBuilder sb=new StringBuilder();
       for(int i=0;i<s.length();i+=2){
        if(i+1<s.length()){
            char ch=s.charAt(i);
            char num=s.charAt(i+1);
            int asc=(int)ch;
            asc+=num-'0';
            sb.append(ch);
            sb.append((char)asc);
        }else{
           sb.append(s.charAt(i));
        }
       } 
       return sb.toString();
    }
}