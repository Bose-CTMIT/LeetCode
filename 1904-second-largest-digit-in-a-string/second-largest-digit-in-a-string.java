class Solution {
    public int secondHighest(String s) {
        int c1=-1,c2=-1;
        for(char c:s.toCharArray()){
            if(c>='0' && c<='9'){
                int x=c-'0';
                if(x>c1){
                    c2=c1;
                    c1=x;
                }else if(x>c2 && x!=c1){
                    c2=x;
                }
            }
        }
        return c2;
    }
}