class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        int res=0;
        Arrays.sort(freq);
        for(int i=0;i<26-k;i++){
            res+=freq[i];
        }
        return res;
    }
}