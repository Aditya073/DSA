class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int count = 0;
        int countOfOnes = 0;
        int countOfZeros = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            if (s.charAt(right) == '1') {
                countOfOnes++;
            } else {
                countOfZeros++;
            }

            while (countOfOnes > k && countOfZeros > k) {
                if (s.charAt(left) == '1') {
                    countOfOnes--;
                } else {
                    countOfZeros--;
                }
                left++;
            }
            
            count += right - left + 1;
        }
        return count;
    }
}