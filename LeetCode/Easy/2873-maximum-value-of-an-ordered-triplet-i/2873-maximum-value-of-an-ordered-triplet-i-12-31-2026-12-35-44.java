class Solution {
    public long maximumTripletValue(int[] nums) {
        long maxValue = Integer.MIN_VALUE;
        int n = nums.length;

        for(int j=1; j<n-1; j++) {
            int mid = nums[j];

            int maxLeft = Integer.MIN_VALUE;
            int maxRight = Integer.MIN_VALUE;

            for(int i=0; i<j; i++) {
                maxLeft = Math.max(maxLeft, nums[i]);
            }

            for(int k=j+1; k<n; k++) {
                maxRight = Math.max(maxRight, nums[k]);
            }

            long value = (long) ( (long) (maxLeft - mid) * maxRight);
            maxValue = Math.max(maxValue, value); 
        }

        if(maxValue<=0) return 0;
        return maxValue;
    }
}