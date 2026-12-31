class Solution {
    public String reorganizeString(String s) {
        int[] charCounts = new int[26];
        for (char c : s.toCharArray()) {
            charCounts[c - 'a']++;
        }

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));

        for (int i = 0; i < 26; i++) {
            if (charCounts[i] > 0) {
                pq.offer(new int[] {i + 'a', charCounts[i]});
            }
        }

        StringBuilder ans = new StringBuilder();
        int[] block = pq.poll();
        ans.append((char) block[0]);
        block[1]--;

        while (!pq.isEmpty()) {
            int[] next = pq.poll();
            ans.append((char) next[0]);
            next[1]--;

            if (block[1] > 0) {
                pq.offer(block);
            }
            block = next;
        }

        if (block[1] > 0) {
            return "";
        }
        return ans.toString();
    }
}