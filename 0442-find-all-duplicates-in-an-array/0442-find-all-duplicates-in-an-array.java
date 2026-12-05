class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int n = nums.length; 
        List<Integer> list = new ArrayList<>();
        int i=0 ;
        while (i < n) {
            if (nums[i] != nums[nums[i]- 1]) {
                int temp = nums[nums[i]- 1];
                    nums[nums[i]-1] = nums[i]; 
                    nums[i] = temp;
            } else {
                i++;
            }
        }
        for(int j = 0; j<n ; j++){
            if(nums[j] != j+1){
                list.add(nums[j]);
            }
        }
        return list ; 
    }
}

