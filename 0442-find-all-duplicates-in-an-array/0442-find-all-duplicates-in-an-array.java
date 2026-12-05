class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int n = nums.length; 
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i<n ; i++){
            while(nums[i] != i+1){
                if(nums[nums[i]- 1] != nums[i]){
                    int temp = nums[nums[i]- 1];
                    nums[nums[i]-1] = nums[i]; 
                    nums[i] = temp; 
                }
                else{
                    if(!list.contains(nums[i])){
                        list.add(nums[i]); 
                    }
                    break; 
                }
            }
            
        }
        return list ; 
    }
}

