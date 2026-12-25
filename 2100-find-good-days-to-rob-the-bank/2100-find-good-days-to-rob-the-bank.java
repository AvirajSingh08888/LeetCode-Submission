class Solution {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        int size = security.length, cnt = 0;

        int[] pre = new int[size];
        int[] suf = new int[size];

        for (int i = 1; i < size; i++) {
            if (security[i] <= security[i - 1]) {
                cnt++;
            } else {
                cnt = 0;
            }
            pre[i] = cnt;
        }

        cnt = 0;

        for (int i = size - 2; i >= 0; i--) {
            if (security[i] <= security[i + 1]) {
                cnt++;
            } else {
                cnt = 0;
            }
            suf[i] = cnt;
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (pre[i] >= time && suf[i] >= time) {
                ans.add(i);
            }
        }

        return ans;
        
    }
}