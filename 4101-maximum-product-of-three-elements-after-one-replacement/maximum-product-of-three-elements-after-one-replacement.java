class Solution {
    public long maxProduct(int[] nums) {
        long m1=0,m2=0;
        for(int i:nums){
            long abs=Math.abs((long)i);
            if(m1<abs){
                m2=m1;
                m1=abs;
            }
            else if(m2<abs){
                m2=abs;
            }
        }
        return 100000*m1*m2;
    }
}