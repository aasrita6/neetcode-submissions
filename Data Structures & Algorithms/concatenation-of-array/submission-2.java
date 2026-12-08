class Solution {
    public int[] getConcatenation(int[] nums) {
        int ans[]=new int[nums.length*2];
        int n=nums.length;
        for(int i=0; i<=nums.length-1;i++){
            ans[i]=ans[i+n]=nums[i];
        }
        return ans;
    }
}