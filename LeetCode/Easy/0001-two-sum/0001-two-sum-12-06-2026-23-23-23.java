class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        int[] res = new int[2];

        for(int i=0; i<n; i++) {
            int extra = target-nums[i];
            if(map.containsKey(extra)) {
                res[0] = i;
                res[1] = map.get(extra);
            } else {
                map.put(nums[i], i);
            }
        }

        return res;
    }
}