class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] res=new int[2*n];
        /*
        for(int i=0;i<n;i++){
            res[i]=nums[i];
            res[i+n]=nums[i];
        }
        */
        System.arraycopy(nums,0,res,0,n);
        System.arraycopy(nums,0,res,n,n);
        return res;
    }
}