class Solution {
    public int minSwaps(String s) {
        int cnt = 0;
        int max = 0;

        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '[') {
                cnt++;
            }
            else {
                cnt--;
            }

            if(cnt < 0) {
                max = Math.max(max, -cnt);
            }
        }

        return (max + 1) / 2;
    }
}