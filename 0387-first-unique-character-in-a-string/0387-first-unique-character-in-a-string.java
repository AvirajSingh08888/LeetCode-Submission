class Solution {
    public int firstUniqChar(String s) {
        int arr[] =new int[26];

        for(char ch : s.toCharArray()) {
            arr[ch - 'a']++;
        }

        int ans =-1;

        for(int i = 0; i < s.length(); i++) {
            if(arr[s.charAt(i) - 'a'] == 1) {
                ans =i;
                break;
            }
        }

        return ans;
    }
}