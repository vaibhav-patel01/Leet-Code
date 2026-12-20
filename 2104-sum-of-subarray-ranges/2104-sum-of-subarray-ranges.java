class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0; 
        for(int i = 0; i < nums.length; i++){
            long max = Long.MIN_VALUE;
            long min = Long.MAX_VALUE;
            for(int j = i; j < nums.length; j++){
                min = Math.min(nums[j], min);
                max = Math.max(nums[j], max);
                sum += max - min; 
            }
        }
        return sum; 
    }
}