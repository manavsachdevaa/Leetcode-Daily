class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                nums[i]=-nums[i];
            }
        }
        Arrays.sort(nums);
        long ans=(long)100000*(long)nums[nums.length-2]*(long)nums[nums.length-1];
        return ans;
    }
}

