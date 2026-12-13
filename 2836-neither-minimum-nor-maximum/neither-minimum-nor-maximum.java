class Solution {
    public int findNonMinOrMax(int[] nums) {
        int min= Integer.MAX_VALUE;
        int max= Integer.MIN_VALUE;
        for(int n:nums){
            if(min>n)min=n;
            if(max<n)max=n;
        }
        for(int n:nums){
            if(n!=max && n!=min) return n;
        }
        return -1;

        /*if(nums.length<3) return -1;
        int a=nums[0],b=nums[1],c=nums[2];
        int max=Math.max(a,Math.max(b,c));
        int min=Math.min(a,Math.min(b,c));
        return a+b+c-min-max;
        */
    }
}