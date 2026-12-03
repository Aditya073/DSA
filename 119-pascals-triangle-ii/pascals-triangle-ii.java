class Solution {
    public List<Integer> getRow(int rowIndex) {
        // output is the particular rowIndex
        List<List<Integer>> ans = new ArrayList<>();

        // for first rowIndex
        ans.add(new ArrayList<Integer>());
        ans.get(0).add(1);
        if (rowIndex == 0)
            return ans.get(0);


        for (int i = 1; i <= rowIndex; i++) {
            List<Integer> prevRow = ans.get(i - 1);

            List<Integer> currRow = new ArrayList<>();
            currRow.add(1);
            for (int j = 1; j < i; j++) {
                currRow.add(prevRow.get(j) + prevRow.get(j - 1));
            }

            currRow.add(1);
            ans.add(currRow);
        }

        return ans.get(rowIndex);
    }
}