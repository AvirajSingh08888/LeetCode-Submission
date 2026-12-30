class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int n = rocks.length;
        int[] diff = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            diff[i] = capacity[i] - rocks[i];
        }

        Arrays.sort(diff);

        for (int i = 0; i < n; i++) {
            if (diff[i] <= additionalRocks) {
                additionalRocks -= diff[i];
                count++;
            } else {
                break;
            }
        }

        return count;
    }
}