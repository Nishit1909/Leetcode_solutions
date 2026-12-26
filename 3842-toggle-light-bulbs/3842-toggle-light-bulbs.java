class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int []c=new int[101];
        ArrayList<Integer> ans=new ArrayList<>();
        for(int x:bulbs){
            c[x]++;
        }
        for(int i=0;i<=100;i++){
            if(c[i]%2==1){
                ans.add(i);
            }
        }
        return ans;

    }
}