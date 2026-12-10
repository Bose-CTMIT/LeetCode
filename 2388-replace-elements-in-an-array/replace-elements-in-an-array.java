class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] op:operations){
            int old=op[0];
            int ne=op[1];
            int id=map.get(old);
            nums[id]=ne;
            map.remove(old);
            map.put(ne,id);
        }
        return nums;
    }
}