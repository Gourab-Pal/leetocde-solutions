class Solution {
    public int majorityElement(int[] nums) {
        int majority = -1;
        int count = 0;

        int n = nums.length;

        for(int i=0; i<n; i++) {
            if(count == 0) {
                majority = nums[i];
                count = 1;
            } else {
                if(nums[i] == majority) {
                    count++;
                } else {
                    count--;
                }
            }
        }
        return majority;
    }
}