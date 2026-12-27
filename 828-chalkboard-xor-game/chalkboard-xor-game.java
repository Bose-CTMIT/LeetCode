class Solution {
    public boolean xorGame(int[] nums) {
        int sum=0;
        for(int n:nums){
            sum^=n;
        }
        return sum==0 || nums.length%2==0;
    }
}