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
    }
}
