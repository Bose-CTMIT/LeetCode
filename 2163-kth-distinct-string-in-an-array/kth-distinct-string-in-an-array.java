class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        Set<String> distinct = new HashSet<>(arr.length);
        Set<String> seen = new HashSet<>(arr.length);

        for (String s : arr) {
            if (seen.add(s)) {
                distinct.add(s);
            } else {
                distinct.remove(s);
            }
        }

        for (String s : arr) {
            if (distinct.contains(s) && --k == 0) {
                return s;
            }
        }

        return "";
        
        /*
        Map<String, Integer> freq = new HashMap<>(arr.length);

        // Pass 1: Count occurrences of each string
        for (String s : arr) {
            freq.merge(s, 1, Integer::sum);
        }

        // Pass 2: Find the k-th string with a frequency of 1
        for (String s : arr) {
            if (freq.get(s) == 1 && --k == 0) {
                return s;
            }
        }

        return "";
        */
    }
}
