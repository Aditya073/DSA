class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0)
            return false;

        PriorityQueue<Integer> minheap = new PriorityQueue<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int card : hand) {
            minheap.offer(card);
            map.put(card, map.getOrDefault(card, 0) + 1);
        }

        while (!minheap.isEmpty()) {
            int first = minheap.peek();

            if (map.get(first) == 0) {
                minheap.poll();
                continue;
            }

            for (int i = 0; i < groupSize; i++) {
                int curr = first + i;

                if (!map.containsKey(curr) || map.get(curr) == 0) {
                    return false;
                }

                map.put(curr, map.get(curr) - 1);
            }
        }

        return true;
    }
}