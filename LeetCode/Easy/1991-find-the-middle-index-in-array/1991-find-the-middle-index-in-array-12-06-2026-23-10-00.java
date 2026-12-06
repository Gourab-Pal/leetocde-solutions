class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = nums[0];
        suffix[n-1] = nums[n-1];

        for(int i=1; i<n; i++) {
            prefix[i] = prefix[i-1] + nums[i];
        }

        for(int j=n-2; j>=0; j--) {
            suffix[j] = suffix[j+1] + nums[j];
        }

        for(int k=0; k<n; k++) {
            if(prefix[k]==suffix[k]) {
                return k;
            }
        }

        return -1;
    }
}