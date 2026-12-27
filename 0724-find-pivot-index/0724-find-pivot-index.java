class Solution {
    public int pivotIndex(int[] nums) {
        int ts = 0;
        int ls = 0;
        int rs = 0;

        for (int i = 0; i < nums.length; i++) {
            ts += nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            rs = ts - nums[i] - ls;

            if (ls == rs) {
                return i;
            }

            ls += nums[i];
        }

        return -1;
    }
}