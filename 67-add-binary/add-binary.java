
class Solution {
    public String addBinary(String a, String b) {
        StringBuilder ans = new StringBuilder();
        int aLen = a.length();
        int bLen = b.length();
        boolean carry = false;

        while (aLen > 0 || bLen > 0) {

            char bitA = aLen > 0 ? a.charAt(aLen - 1) : '0';
            char bitB = bLen > 0 ? b.charAt(bLen - 1) : '0';

            if (bitA == '0' && bitB == '0') {
                ans.append(carry ? '1' : '0');
                carry = false;
            }
            else if (bitA == '0' && bitB == '1') {
                if (carry) {
                    ans.append('0');
                    carry = true;
                } else {
                    ans.append('1');
                    carry = false;
                }
            }
            else if (bitA == '1' && bitB == '0') {
                if (carry) {
                    ans.append('0');
                    carry = true;
                } else {
                    ans.append('1');
                    carry = false;
                }
            }
            else if (bitA == '1' && bitB == '1') {
                ans.append(carry ? '1' : '0');
                carry = true;
            }

            if (aLen > 0) aLen--;
            if (bLen > 0) bLen--;
        }

        if (carry) {
            ans.append('1');
        }

        return ans.reverse().toString();
    }
}
