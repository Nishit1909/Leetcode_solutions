class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.length()==0){
            return new ArrayList<>();
        }
        String[] map={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        StringBuilder s=new StringBuilder();
        List<String> res=new ArrayList<>();
        return fun(map,digits,0,s,res);

    }
    public List<String> fun(String[] map,String digits,int idx,StringBuilder s,List<String> res){
        if(idx==digits.length()){
            res.add(s.toString());
            return res;
        }
        char ch=digits.charAt(idx);
        String letter=map[ch-'0'];
        for(int i=0;i<letter.length();i++){
            s.append(letter.charAt(i));
            fun(map,digits,idx+1,s,res);
            s.deleteCharAt(s.length()-1);
        }
        return res;
    }
}