class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = new ArrayList<>();
        int left = 0; 
        int right = arr.length-1;

        if(arr.length == 1){
            ans.add(arr[0]);
            return ans;
        }
        if(k == arr.length){
            for(int num : arr){
                ans.add(num);
            }
            return ans;
        }

        while(left < right){
            int mid = left + (right - left)/2;

            if(arr[mid] >= x){
                right = mid;
            }
            else{
                left = mid + 1;
            }
        }
        left = right - 1;

        int i = 0;
        while(i < k){
            if(left == -1){
                right++;
            }
            else if(right == arr.length){
                left--;
            }
            else if(Math.abs(arr[left] - x) > Math.abs(arr[right] - x)){
                right++;
            }
            else{
                left--;
            }
            i++;
        }

        for(int j = left+1; j < right; j++){
            ans.add(arr[j]);
        }
        return ans;
    }
}