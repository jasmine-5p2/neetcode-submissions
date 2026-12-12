class Solution {
    public int maxSubArray(int[] nums) {
        int left = 0;
        int right = 0;
        int max = Integer.MIN_VALUE;
        int sum=0;
        if(nums.length==1){
            return nums[0];
        }
        while(right<nums.length){
            sum=sum+nums[right];
             max = Math.max(max,sum);
            while(sum<0){
               
                sum=sum-nums[left];
                left++;
                

            }

            right++;
        }

        return max;
        
    }
}
