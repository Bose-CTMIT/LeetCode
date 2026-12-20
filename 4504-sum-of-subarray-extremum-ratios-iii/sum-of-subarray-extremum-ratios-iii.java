class Solution {
    public long extremumRatioSum(int[] nums) {
        long res=0;
        int count=1;
        for(int i=1;i<nums.length;i++){
            if( nums[i-1]==nums[i]){
                count++;
            }
            else{
                count=1;
            }
            res+=count;
        }
        return res+1;
    }
}