class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];
        Deque<Integer> stack = new ArrayDeque<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        
        stack.push(0);
        for (int i = 1; i < nums2.length; i++) {
           while(true){
            if(stack.isEmpty()){
                stack.push(i);
                break;
            }

            int index = stack.peek();

            if(nums2[i] > nums2[index]){
                map.put(nums2[index], nums2[i]);
                stack.pop();
            }
            else{
                stack.push(i);
                break;
            }
           }

        }

        // map ---> [{1:3}, {3:4}]
        for(int j = 0; j < nums1.length; j++){
            if(map.containsKey(nums1[j])){
                ans[j] = map.get(nums1[j]);
            }
            else{
                ans[j] = -1;
            }
            
        }

        return ans;
    }
}