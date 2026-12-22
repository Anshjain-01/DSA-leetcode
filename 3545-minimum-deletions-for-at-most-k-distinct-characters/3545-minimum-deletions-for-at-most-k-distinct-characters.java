class Solution {
    public int minDeletion(String s, int k) {
       HashMap<Character,Integer> map=new HashMap<>();
       for(int i=0;i<s.length();i++){
        map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
       }
       List<Character> list=new ArrayList<>(map.keySet());
       list.sort((a,b) -> map.get(b)-map.get(a));
       int count=0;
       for(int i=0;i<list.size();i++){
        if(k<=0){
            count+=map.get(list.get(i));
        }
        else{
            k--;
        }
       }
       return count;
    }
}