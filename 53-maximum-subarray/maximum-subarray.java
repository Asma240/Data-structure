class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int best=nums[0];
        for(int i=1;i<nums.length;i++){
            currentSum = Math.max(nums[i],currentSum+nums[i]);
            best=Math.max(best,currentSum);

        }
        return best;
        
    }
}