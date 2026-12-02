class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();

        ans.add(new ArrayList<Integer>());
        ans.get(0).add(1); // first section [[1]]

        for (int i = 1; i < numRows; i++) {
            List<Integer> section = new ArrayList<>();

            List<Integer> prevSection = ans.get(i - 1);
            section.add(1); // first 1

            for (int j = 1; j < i; j++) {
                section.add(prevSection.get(j) + prevSection.get(j - 1));
            }

            section.add(1); // last 1
            ans.add(section);
        }
        return ans;

    }
}