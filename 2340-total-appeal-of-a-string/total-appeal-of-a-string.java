class Solution {
    public long appealSum(String s) {
        long res=0;
        long tot=0;
        int[] freq=new int[26];
        Arrays.fill(freq,-1);
        for(int i=0;i<s.length();i++){
            int ind= s.charAt(i) - 'a';
            tot+= i-freq[ind];
            res+=tot;
            freq[ind]=i;
        }
        return res;
    }
}