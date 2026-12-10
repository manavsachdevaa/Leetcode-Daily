class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] arr:operations){
            int old=arr[0];
            int new_i=arr[1];
            if(map.containsKey(old) && !map.containsKey(new_i)){
                int idx=map.get(old);
                nums[idx]=new_i;
                map.remove(old);
                map.put(new_i,idx);
            }
        }
        return nums;
    }
}

