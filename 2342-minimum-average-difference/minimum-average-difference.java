class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int num:nums){
            sum+=num;
        }
        long leftsum=0;
        long min=Integer.MAX_VALUE;
        int res=0;
        for(int i=0;i<n;i++){
            leftsum+=nums[i];
            long rightsum=sum-leftsum;
            long lavg=leftsum/(i+1);
            long ravg=(n-1==i)?0:rightsum/(n-i-1);
            long diff=Math.abs(lavg-ravg);
            if(diff==0) return i;
            if(diff<min){
                min=diff;
                res=i;
            }
        }
        return res;
    }
}