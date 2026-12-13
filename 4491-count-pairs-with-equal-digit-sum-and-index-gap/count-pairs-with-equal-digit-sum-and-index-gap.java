class Solution {
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        int[] sum=new int[n];
        for(int i=0;i<n;i++){
            int s1=0;
            if(nums[i]<10) sum[i]=nums[i];
            else{
                while(nums[i]>0){
                    s1+=(nums[i]%10);
                    nums[i]/=10;
                }
                sum[i]=s1;
                //System.out.println(sum[i]);
            }
            //System.out.println(sum[i]);
        }
        long res=0;
        int mingap=Math.max(1,d);
        int[] freq=new int[200];
        for(int i=0;i<n;i++){
            if(i-mingap>=0){
                freq[sum[i-mingap]]++;
            }
            res+=freq[sum[i]];
        }
        return res;
    }
}