class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String,String> map=new HashMap<>();
        for(List<String> p:knowledge){
            map.put(p.get(0),p.get(1));
        }
        StringBuilder res=new StringBuilder();
        StringBuilder key=new StringBuilder();
        boolean check=false;
        for(char c:s.toCharArray()){
            if(c=='('){
                check=true;
                key.setLength(0);
            }
            else if(c==')'){
                check=false;
                String k=key.toString();
                res.append(map.getOrDefault(k,"?"));
            }
            else if(check){
                key.append(c);
            }
            else{
                res.append(c);
            }
        }
        return res.toString();
    }
}