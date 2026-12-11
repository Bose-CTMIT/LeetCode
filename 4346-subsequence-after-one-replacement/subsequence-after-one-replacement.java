class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        /*int n = s.length();
        int m = t.length();
        
        if (n > m) return false;
        
        // pref[i] stores the earliest index in t where s[0...i] finishes matching
        int[] pref = new int[n];
        Arrays.fill(pref, m); // Initialize to an invalid out-of-bounds index
        
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                break; // No further prefix can be matched
            }
        }
        
        // If the entire string s already matches without any replacements
        if (pref[n - 1] < m) return true;
        
        // suff[i] stores the latest index in t where s[i...n-1] starts matching
        int[] suff = new int[n];
        Arrays.fill(suff, -1); // Initialize to an invalid out-of-bounds index
        
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                break; // No further suffix can be matched
            }
        }
        
        // Try replacing character at index i in s
        for (int i = 0; i < n; i++) {
            int leftEnd = (i == 0) ? -1 : pref[i - 1];
            int rightStart = (i == n - 1) ? m : suff[i + 1];
            
            // Ensure both prefix and suffix are valid and leave at least 1 character in t between them
            if (leftEnd < m && rightStart >= 0 && leftEnd + 1 < rightStart) {
                return true;
            }
        }
        
        return false;
        */
        if(s.length() > t.length()) return false;
        int i=0, j=0, m=s.length();
        for(int k=0;k<t.length();k++){
            char ch=t.charAt(k);
            if(s.charAt(i)==(ch)) i++;
            i=Math.max(i, j+1);
            if(s.charAt(j)==(ch)) j++;
            if(i==m || j==m) return true;
        }
        return false;
    }
}
