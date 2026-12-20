class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (char c : map.keySet()) {
            maxHeap.offer(new int[] { c, map.get(c) });
        }

        StringBuilder ans = new StringBuilder();

        while (!maxHeap.isEmpty()) {
            int[] temp = maxHeap.poll();

            for (int i = 0; i < temp[1]; i++) {
                ans.append((char) temp[0]);
            }

        }

        return ans.toString();

    }
}