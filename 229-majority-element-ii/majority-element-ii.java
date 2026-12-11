class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1=0,c2=0,can1=0,can2=0;
        for(int n:nums){
            if(n==can1) c1++;
            else if(n==can2) c2++;
            else if(c1==0){
                c1++;
                can1=n;
            }
            else if(c2==0){
                c2++;
                can2=n;
            }
            else{
                c1--;
                c2--;
            }
        }
        c1=0;c2=0;
        for(int n:nums){
            if(n==can1) c1++;
            else if(n==can2) c2++;
        }
        List<Integer> list=new ArrayList<>();
        int n=nums.length/3;
        if(c1>n) list.add(can1);
        if(c2>n) list.add(can2);
        return list;
    }
}