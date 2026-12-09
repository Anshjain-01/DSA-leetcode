class Solution {
    public List<Integer> getRow(int rowIndex) { 
    List<List<Integer>> ans=new ArrayList<>();
     //if(rowIndex)return new ArrayList<>();
    for(int i=1;i<=rowIndex+1;i++){
        List<Integer> list=new ArrayList<>();
        if(ans.size()==0){
            list.add(1);
            ans.add(list);
            continue;
        }
        List<Integer> temp=ans.get(ans.size()-1);
        for(int j=0;j<temp.size();j++){
            int present=temp.get(j);
            if(list.size()==0){
                list.add(present);
            }
            if(j+1<temp.size()){
                list.add(present+temp.get(j+1));
            }
            else{
                list.add(present);
            }
        }
        ans.add(list);
    }
    return ans.get(ans.size()-1); 
    }
}