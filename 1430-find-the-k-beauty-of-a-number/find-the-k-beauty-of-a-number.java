class Solution {
    public int divisorSubstrings(int num, int k) {
        int count = 0;
        int i = 0;
        while (i <= String.valueOf(num).length() - k) {
            int val = Integer.parseInt(String.valueOf(num).substring(i, k+i));
            if(val != 0 && num % val == 0){
                count++;
            }

            i++;
        }

        return count;
    }
}