class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if(n == 1) return 1; 
        int max =0, prevLength = 0; 
        int i = 0, j = 0 ;
        while(j < n){
            while(j+1 < n && nums[j+1] >= nums[j]){
                j++; 
            }
            int prev= j-i+1; 
            max = Math.max(max, Math.min(prev+1, n));
            if (i >= 2) {
                boolean changeLeft = (nums[i - 2] <= nums[i]);

                boolean changeCurr = (i + 1 < n) && (nums[i - 1] <= nums[i + 1]);

                if (changeLeft || changeCurr) {
                    max = Math.max(max, prevLength + prev);
                }
            }

            prevLength = prev;
            i = j + 1;
            j = i;
            
        }
        return max; 
    }
}