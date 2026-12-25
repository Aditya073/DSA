class Solution {
    public int maximumLengthSubstring(String s) {
        int ans = 0;
        int[] map = new int[26];
        int left = 0;

        for(int right = 0; right < s.length(); right++){
            map[s.charAt(right) - 'a']++;

            while(map[s.charAt(right) - 'a'] > 2){
                map[s.charAt(left) - 'a']--;

                left++;
            }
            ans = Math.max(ans, right-left+1);
        }
        return ans;
    }
}