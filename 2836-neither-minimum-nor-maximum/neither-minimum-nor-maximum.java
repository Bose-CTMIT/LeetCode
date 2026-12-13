class Solution {
    public int findNonMinOrMax(int[] nums) {
        /*int m1=0,m2=0,min=101;
        for(int n:nums){
            if(n>m1){
                m2=m1;
                m1=n;
            }
            else if (n>m2){
                m2=n;
            }
            if(min>n){
                min=n;
            }
        }
        //System.out.println(m1+""+m2+""+min);
        if(m1==m2 || m2==min) return -1;
        return m2;
        */
        if(nums.length<3) return -1;
        int a=nums[0],b=nums[1],c=nums[2];
        int max=Math.max(a,Math.max(b,c));
        int min=Math.min(a,Math.min(b,c));
        return a+b+c-min-max;
    }
}