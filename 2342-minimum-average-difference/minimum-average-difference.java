class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total_sum=0;
        for(int ele:nums){
            total_sum+=ele;
        }
        long sum=0;
        long min_diff=Long.MAX_VALUE;
        int min_idx=-1;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            long rem=total_sum-sum;
            long avg1=sum/(i+1);
            if((nums.length-i-1)!=0){
                long avg2=rem/(nums.length-i-1);
                long diff=Math.abs(avg1-avg2);
                if(diff<min_diff){
                    min_diff=diff;
                    min_idx=i;
                }
                
            }
            else{
                long diff=avg1;
                if(diff<min_diff){
                    min_diff=diff;
                    min_idx=i;
                }
                
            }
            
            
        }
        return min_idx;
    }
}