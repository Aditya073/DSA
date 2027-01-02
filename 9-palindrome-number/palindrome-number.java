class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0)
            return false;
        if (x < 10)
            return true;

        String s1 = Integer.toString(x);
        
        int left = 0;
        int right = s1.length() - 1;
        while (left < right) {
            if (s1.charAt(left) != s1.charAt(right))
                return false;

            left++;
            right--;
        }
        return true;
    }
}