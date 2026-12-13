class Solution {
    public int lengthOfLastWord(String s) {
        //String[] str=s.trim().split(" ");
        //return str[str.length-1].length();
        int res=0;
        int i=s.length()-1;
        while(i>=0 && s.charAt(i)==' '){
            i--;
        }
        while(i>=0 && s.charAt(i)!=' '){
            res++;
            i--;
        }
        return res;
    }
}