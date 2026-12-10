class Solution {
    public int[] sortArray(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        int min=nums[0],max=nums[0];
        for(int num:nums){
            min=Math.min(min,num);
            max=Math.max(max,num);
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int ind=0;
        for(int i=min;i<=max;i++){
            while(map.getOrDefault(i,0)>0){
                nums[ind++]=i;
                map.put(i,map.get(i)-1);
            }
        }
        return nums;
    }
}