class Solution {
    public int arrayPairSum(int[] nums) {
      /*  [1,2,3,4]
      1,2  ---> 1
      4,3  ---> 3
      1,3  ---> 1
      4,2  ---> 2
      2,3  ---> 2
      1,4  ---> 1
      */
      Arrays.sort(nums);
      int max = 0;

      for(int i = 0; i < nums.length; i = i+2){
        max = max + nums[i];
      }

      return max;
    } 
}