class Solution {
    public boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums);
        boolean f=false;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1])
            {
                f=true;
                break;
            }
        }
        return f;
    }
}