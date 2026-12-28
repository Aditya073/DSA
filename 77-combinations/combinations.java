class Solution {
    int n;
    int k;

    public List<List<Integer>> combine(int n, int k) {
        this.n = n;
        this.k = k;

        int[] nums = new int[n];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = i + 1;
        }

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> choices = new ArrayList<>();

        backtracking(nums, 0, ans, choices);

        return ans;
    }

    public void backtracking(int[] nums, int start, List<List<Integer>> ans, List<Integer> choices) {
        if (choices.size() == k) { // <>// <1>
            ans.add(new ArrayList<>(choices)); // <1,2>
            return;
        }

        for (int i = start; i < n; i++) {
            choices.add(nums[i]); //<1> // <1,2>

            backtracking(nums, i + 1, ans, choices); // i = 1

            choices.remove(choices.size() - 1);
        }
    }
}