
class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int p1 = 0;
        int p2 = n - 1;

        while(p1 < p2) {
            int m = p1 + (p2 - p1) / 2;

            if(m % 2 == 0) {
                if(nums[m] == nums[m+1]) {
                    p1 = m + 2;
                } else {
                    p2 = m;
                }
            } else {
                if(nums[m] == nums[m-1]) {
                    p1 = m + 1;
                } else {
                    p2 = m - 1;
                }
            }
        }

        return nums[p1];
    }
}
