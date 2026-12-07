class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int n = nums.length;
        int current = 0;

        for(int i=0; i<n; i++) {
            if(current<0) {
                current = 0;
            }
            current = current + nums[i];
            maxSum = Math.max(current, maxSum);
        }
        return maxSum;
    }
}