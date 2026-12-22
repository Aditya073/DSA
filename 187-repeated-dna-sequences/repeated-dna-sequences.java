class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> ans = new ArrayList<>();
        if (s.length() < 10)
            return ans;

        HashMap<String, Integer> map = new HashMap<>();

        StringBuilder str = new StringBuilder();
        for (int right = 0; right < s.length(); right++) {
            str.append(s.charAt(right));

            if (str.length() == 10) {
                String temp = str.toString();
                map.put(temp, map.getOrDefault(temp, 0) + 1);

                str.deleteCharAt(0);
            }
        }

        for (String c : map.keySet()) {
            if (map.get(c) > 1) {
                ans.add(c);
            }
        }

        return ans;

    }
}