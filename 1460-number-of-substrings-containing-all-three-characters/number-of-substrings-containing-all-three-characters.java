class Solution {
    public int numberOfSubstrings(String s) {
        int ans = 0;
        int left = 0;
        int[] map = new int[3];

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            map[c - 'a']++;

            while (map[0] > 0 && map[1] > 0 && map[2] > 0) {
                ans += s.length()-right;
                map[s.charAt(left) - 'a']--;
                left++;
            }

        }
        return ans;
    }
}